package _23010310034_Abdulkadir_Gul;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class _23010310034_main {
	public static void main(String[] args) {
		try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\abdul\\Desktop\\boole.txt"))) {
			String satir = br.readLine();
			satir = satir.substring(4);
			String[] ifadeler = satir.split(" ");
			int seviye = _23010310034_seviyeSayisiBul(ifadeler);
			System.out.println("boole.txt dosyası okundu.");
			_23010310034_yazdir(ifadeler, seviye);
			char birinciDegisken = _23010310034_birinciDegiskenBul(ifadeler);
			char ikinciDegisken = _23010310034_ikinciDegiskenBul(birinciDegisken, ifadeler);
			char ucuncuDegisken = _23010310034_ucuncuDegiskenBul(birinciDegisken, ikinciDegisken, ifadeler);
			int birinciDeger = _23010310034_birinciDegerAl(birinciDegisken);
			int ikinciDeger = _23010310034_ikinciDegerAl(ikinciDegisken);
			int ucuncuDeger = _23010310034_ucuncuDegerAl(ucuncuDegisken);

			_23010310034_sonucYazdir(ifadeler, birinciDegisken, birinciDeger, ikinciDegisken, ikinciDeger,
					ucuncuDegisken, ucuncuDeger);

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	public static void _23010310034_sonucYazdir(String[] ifadeler, char birinciDegisken, int birinciDeger,
			char ikinciDegisken, int ikinciDeger, char ucuncuDegisken, int ucuncuDeger) {
		ArrayList<Integer> sonucDegerleri = new ArrayList<>();
		for (String ifade : ifadeler) {
			for (int i = 0; i < ifade.length(); i++) {
				if (ifade.charAt(i) == '+') {
					continue;
				}
				if ((ifade.charAt(i) == birinciDegisken && birinciDeger == 0) || (i + 1 < ifade.length()
						&& ifade.charAt(i) == birinciDegisken && birinciDeger == 1 && ifade.charAt(i + 1) == '’')) {
					sonucDegerleri.add(0);
					break;
				} else if ((ifade.charAt(i) == ikinciDegisken && ikinciDeger == 0) || (i + 1 < ifade.length()
						&& ifade.charAt(i) == ikinciDegisken && ikinciDeger == 1 && ifade.charAt(i + 1) == '’')) {
					sonucDegerleri.add(0);
					break;
				} else if ((ifade.charAt(i) == ucuncuDegisken && ucuncuDeger == 0) || (i + 1 < ifade.length()
						&& ifade.charAt(i) == ucuncuDegisken && ucuncuDeger == 1 && ifade.charAt(i + 1) == '’')) {
					sonucDegerleri.add(0);
					break;
				} else {
					sonucDegerleri.add(1);
				}

			}
		}
		for (int i = 0; i < sonucDegerleri.size(); i++) {

			if (sonucDegerleri.get(i) == 1) {
				System.out.print("\nDevrenin sonucu: 1");
				return;
			}

		}
		System.out.print("\nDevrenin sonucu: 0");
		return;
	}

	public static int _23010310034_birinciDegerAl(char birinciDegisken) {
		Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("\n" + birinciDegisken + " değişkenin değerini giriniz: ");
			int birinciDeger = scanner.nextInt();
			if (birinciDeger == 1 || birinciDeger == 0) {
				return birinciDeger;
			} else {
				System.out.println(
						"Geçersiz Değer! Girdiğiniz değer 1 (true) ya da 0 (false) olmalıdır, Tekrar giriniz!");
			}
		}

	}

	public static int _23010310034_ikinciDegerAl(char ikinciDegisken) {
		Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("\n" + ikinciDegisken + " değişkenin değerini giriniz: ");
			int ikinciDeger = scanner.nextInt();
			if (ikinciDeger == 1 || ikinciDeger == 0) {
				return ikinciDeger;
			} else {
				System.out.println(
						"Geçersiz Değer! Girdiğiniz değer 1 (true) ya da 0 (false) olmalıdır, Tekrar giriniz!");
			}
		}
	}

	public static int _23010310034_ucuncuDegerAl(char ucuncuDegisken) {
		Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("\n" + ucuncuDegisken + " değişkenin değerini giriniz: ");
			int ucuncuDeger = scanner.nextInt();
			if (ucuncuDeger == 1 || ucuncuDeger == 0) {
				return ucuncuDeger;
			} else {
				System.out.println(
						"Geçersiz Değer! Girdiğiniz değer 1 (true) ya da 0 (false) olmalıdır, Tekrar giriniz!");
			}
		}
	}

	public static char _23010310034_birinciDegiskenBul(String[] ifadeler) {
		return ifadeler[0].charAt(0);
	}

	public static char _23010310034_ikinciDegiskenBul(char birinciDegisken, String[] ifadeler) {
		for (String ifade : ifadeler) {
			for (int i = 0; i < ifade.length(); i++) {
				if (ifade.charAt(i) == birinciDegisken || ifade.charAt(i) == '’' || ifade.charAt(i) == '+') {
					continue;
				}
				return ifade.charAt(i);

			}
		}
		return 'x';
	}

	public static char _23010310034_ucuncuDegiskenBul(char birinciDegisken, char ikinciDegisken, String[] ifadeler) {
		for (String ifade : ifadeler) {
			for (int i = 0; i < ifade.length(); i++) {
				if (ifade.charAt(i) == birinciDegisken || ifade.charAt(i) == ikinciDegisken || ifade.charAt(i) == '’'
						|| ifade.charAt(i) == '+') {
					continue;
				}
				return ifade.charAt(i);

			}
		}
		return 'x';
	}

	public static void _23010310034_yazdir(String[] ifadeler, int seviye) {
		boolean veVarmi = false;
		boolean veyaVarmi = false;
		boolean degilVarmi = false;

		for (String ifade : ifadeler) {
			if (ifade.equals("+")) {
				veyaVarmi = true;
			}
			if ((ifade.length() == 2 && !ifade.contains("’")) || (ifade.length() > 2)) {
				veVarmi = true;
			}
			if (ifade.contains("’")) {
				degilVarmi = true;
			}
		}
		if (seviye == 3) {
			System.out.print("Devre 3 seviyelidir.\n1.Seviye için: \n	Kapı Türü DEĞİL, ");
			_23010310034_degilKapisi(ifadeler);
			System.out.print("2. Seviye için:\n	Kapı türü VE, ");
			_23010310034_veKapisi(ifadeler);
			System.out.println("3. Seviye için:\n	Kapı türü VEYA, 1 tane kapı var.");
			_23010310034_veyaKapisi(ifadeler);
		} else if (seviye == 2 && veVarmi) {
			System.out.print("Devre 2 seviyelidir.\n1.Seviye için: \n	Kapı Türü VE, ");
			_23010310034_veKapisi(ifadeler);
			System.out.println("2. Seviye için:\n	Kapı türü VEYA, 1 tane kapı var.");
			_23010310034_veyaKapisi(ifadeler);

		} else if (seviye == 2 && degilVarmi) {
			System.out.print("Devre 2 seviyelidir.\n1.Seviye için: \n	Kapı Türü DEĞİL, ");
			_23010310034_degilKapisi(ifadeler);
			System.out.println("2. Seviye için:\n	Kapı türü VEYA, 1 tane kapı var.");
			_23010310034_veyaKapisi(ifadeler);

		} else {
			System.out.print("Devre 1 seviyelidir.\n1.Seviye için: \n	Kapı Türü VEYA, ");
			_23010310034_veyaKapisi(ifadeler);

		}

	}

	public static int _23010310034_seviyeSayisiBul(String[] ifadeler) {

		boolean veVarmi = false;
		boolean veyaVarmi = false;
		boolean degilVarmi = false;

		for (String ifade : ifadeler) {
			if (ifade.equals("+")) {
				veyaVarmi = true;
			}
			if ((ifade.length() == 2 && !ifade.contains("’")) || (ifade.length() > 2)) {
				veVarmi = true;
			}
			if (ifade.contains("’")) {
				degilVarmi = true;
			}
		}
		if (veVarmi && veyaVarmi && degilVarmi) {
			return 3;
		} else if ((veVarmi && veyaVarmi) || (veVarmi && degilVarmi) || (veyaVarmi && degilVarmi)) {
			return 2;
		} else if (veVarmi || veyaVarmi || degilVarmi) {
			return 1;
		}

		return 0;
	}

	public static void _23010310034_degilKapisi(String[] ifadeler) {
		int toplamDegilKapiSayisi = 0;
		for (String ifade : ifadeler) {
			if (ifade.contains("’")) {
				toplamDegilKapiSayisi += _23010310034_degilKapisiSay(ifade);
			}
		}
		System.out.println(toplamDegilKapiSayisi + " tane kapı var.");
		int kapiGezinme = 1;
		for (String ifade : ifadeler) {
			for (int i = 0; i < ifade.length(); i++) {
				if (ifade.charAt(i) == '’') {
					System.out.println("	" + kapiGezinme + ".Kapının Girişi: " + ifade.charAt(i - 1));
					kapiGezinme++;
				}
			}
		}

	}

	public static void _23010310034_veKapisi(String[] ifadeler) {
		int kapiSayisi = 1;
		int degilKapiSayaci = 1;
		int toplamVeKapisi = _23010310034_veKapisiSay(ifadeler);
		System.out.println(toplamVeKapisi + " tane kapı var.");
		for (String ifade : ifadeler) {
			if (ifade.equals("+") || ifade.length() == 1)
				continue;
			if (ifade.length() == 2 && ifade.charAt(1) == '’') {
				degilKapiSayaci++;
				continue;

			}

			int veGirisSayisi = _23010310034_veGirisiSay(ifade);

			System.out.print("	" + kapiSayisi + ". Kapı " + veGirisSayisi + "-girişli ve girişleri: ");

			for (int i = 0; i < ifade.length(); i++) {
				char c = ifade.charAt(i);
				if (c == '’') {
					System.out.print(degilKapiSayaci + ". DEĞİL kapısı, ");
					degilKapiSayaci++;
				} else {

					if (i == ifade.length() - 1 || ifade.charAt(i + 1) != '’') {
						System.out.print(c + ", ");
					}
				}
			}

			System.out.println();
			kapiSayisi++;
		}
	}

	public static void _23010310034_veyaKapisi(String[] ifadeler) {
		int veyaGirisSayisi = _23010310034_veyaGirisiSay(ifadeler);
		System.out.print("	1. Kapı " + veyaGirisSayisi + "-girişli ve girişleri: ");
		int veyaKapiSayaci = 0;
		int degilKapiSayaci = 0;
		int veKapiSayaci = 0;

		for (String ifade : ifadeler) {
			if (ifade.length() == 2 && ifade.charAt(1) == '’') {
				degilKapiSayaci++;
				System.out.print(degilKapiSayaci + ". DEĞİL kapısı, ");
				continue;
			}
			if (ifade.equals("+")) {
				continue;
			} else if (ifade.length() == 1) {
				System.out.print(ifade.charAt(0) + ", ");
				veyaKapiSayaci++;
				continue;
			} else {
				veyaKapiSayaci++;
				veKapiSayaci++;
				System.out.print(veKapiSayaci + ". VE kapısı, ");
			}
			for (int i = 0; i < ifade.length(); i++) {
				if (ifade.charAt(i) == '’') {
					degilKapiSayaci++;
				}
			}

		}
	}

	public static int _23010310034_degilKapisiSay(String ifade) {
		int sayac = 0;
		for (int i = 0; i < ifade.length(); i++) {
			if (ifade.charAt(i) == '’') {
				sayac++;
			}
		}
		return sayac;
	}

	public static int _23010310034_veKapisiSay(String[] ifadeler) {
		int toplamVeKapisi = 0;
		for (String ifade : ifadeler) {
			if (!ifade.contains("+") && ifade.length() != 1) {
				toplamVeKapisi++;
			}
		}
		return toplamVeKapisi;
	}

	public static int _23010310034_veyaGirisiSay(String[] ifadeler) {
		int veyaGirisSayisi = 1;
		for (String ifade : ifadeler) {
			if (ifade.equals("+")) {
				veyaGirisSayisi++;
			}
		}
		return veyaGirisSayisi;
	}

	public static int _23010310034_veGirisiSay(String ifade) {
		int sayac = 0;
		for (int i = 0; i < ifade.length(); i++) {
			if (ifade.charAt(i) != '’' && ifade.charAt(i) != '+') {
				sayac++;
			}

		}
		return sayac;
	}
}
