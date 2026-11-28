package com.apple.android.music.settings2.model;

import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p118F9.C1363i;
import p118F9.C1364j;
import p170I.C2089Y0;
import p195J3.C2501h;
import p295O1.C4292f;
import p388Sa.C5776M;
import p388Sa.C5777N;
import p388Sa.C5780Q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;

/* JADX INFO: renamed from: com.apple.android.music.settings2.model.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15100b {

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC15100b {

        /* JADX INFO: renamed from: a */
        public final String f51306a;

        /* JADX INFO: renamed from: b */
        public final boolean f51307b;

        /* JADX INFO: renamed from: c */
        public final List<b> f51308c;

        /* JADX INFO: renamed from: d */
        public final CharSequence f51309d;

        /* JADX INFO: renamed from: e */
        public final boolean f51310e;

        /* JADX INFO: renamed from: f */
        public final float f51311f;

        public a() {
            throw null;
        }

        public a(String title, List list, CharSequence charSequence, int i10) {
            title = (i10 & 1) != 0 ? "" : title;
            charSequence = (i10 & 8) != 0 ? null : charSequence;
            C19981l.m26525g(title, "title");
            this.f51306a = title;
            this.f51307b = true;
            this.f51308c = list;
            this.f51309d = charSequence;
            this.f51310e = true;
            this.f51311f = 0;
        }

        @Override // com.apple.android.music.settings2.model.AbstractC15100b
        /* JADX INFO: renamed from: a */
        public final String mo19119a() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f51306a, aVar.f51306a) && this.f51307b == aVar.f51307b && C19981l.m26521c(this.f51308c, aVar.f51308c) && C19981l.m26521c(this.f51309d, aVar.f51309d) && this.f51310e == aVar.f51310e && C4292f.m6472e(this.f51311f, aVar.f51311f);
        }

        public final int hashCode() {
            int iM2293d = C1363i.m2293d(C1364j.m2296b(this.f51306a.hashCode() * 31, 31, this.f51307b), 31, this.f51308c);
            CharSequence charSequence = this.f51309d;
            return Float.hashCode(this.f51311f) + C1364j.m2296b((iM2293d + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31, this.f51310e);
        }

        public final String toString() {
            return "PreferenceCategory(title=" + this.f51306a + ", enabled=" + this.f51307b + ", preferenceItems=" + this.f51308c + ", summary=" + ((Object) this.f51309d) + ", hasDividers=" + this.f51310e + ", dividerEndIndent=" + C4292f.m6473g(this.f51311f) + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo19119a();

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends AbstractC15100b {

        /* JADX INFO: renamed from: a */
        public final boolean f51312a = true;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends b {

            /* JADX INFO: renamed from: b */
            public final String f51313b;

            /* JADX INFO: renamed from: c */
            public final String f51314c;

            /* JADX INFO: renamed from: d */
            public final boolean f51315d;

            /* JADX INFO: renamed from: e */
            public final String f51316e;

            /* JADX INFO: renamed from: f */
            public final String f51317f;

            /* JADX INFO: renamed from: g */
            public final String f51318g;

            /* JADX INFO: renamed from: h */
            public final boolean f51319h;

            /* JADX INFO: renamed from: i */
            public final InterfaceC21222a<Unit> f51320i;

            public a() {
                throw null;
            }

            public a(String title, String str, String usersInitials, String str2, String str3, InterfaceC21222a interfaceC21222a, int i10) {
                str3 = (i10 & 64) != 0 ? null : str3;
                C19981l.m26525g(title, "title");
                C19981l.m26525g(usersInitials, "usersInitials");
                this.f51313b = title;
                this.f51314c = str;
                this.f51315d = true;
                this.f51316e = usersInitials;
                this.f51317f = str2;
                this.f51318g = str3;
                this.f51319h = true;
                this.f51320i = interfaceC21222a;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51313b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return C19981l.m26521c(this.f51313b, aVar.f51313b) && C19981l.m26521c(this.f51314c, aVar.f51314c) && this.f51315d == aVar.f51315d && C19981l.m26521c(this.f51316e, aVar.f51316e) && C19981l.m26521c(this.f51317f, aVar.f51317f) && C19981l.m26521c(this.f51318g, aVar.f51318g) && this.f51319h == aVar.f51319h;
            }

            public final int hashCode() {
                Boolean bool = Boolean.FALSE;
                Boolean boolValueOf = Boolean.valueOf(this.f51315d);
                Boolean boolValueOf2 = Boolean.valueOf(this.f51319h);
                return Objects.hash(this.f51313b, bool, this.f51314c, boolValueOf, this.f51316e, this.f51317f, this.f51318g, bool, boolValueOf2, bool);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26191b extends b {

            /* JADX INFO: renamed from: b */
            public final String f51321b;

            /* JADX INFO: renamed from: c */
            public final String f51322c;

            /* JADX INFO: renamed from: d */
            public final boolean f51323d;

            /* JADX INFO: renamed from: e */
            public final String f51324e;

            /* JADX INFO: renamed from: f */
            public final C5776M f51325f;

            /* JADX INFO: renamed from: g */
            public final boolean f51326g;

            /* JADX INFO: renamed from: h */
            public final boolean f51327h;

            /* JADX INFO: renamed from: i */
            public final boolean f51328i;

            /* JADX INFO: renamed from: j */
            public final InterfaceC21222a<Unit> f51329j;

            public C26191b() {
                throw null;
            }

            public C26191b(String title, String str, boolean z10, String str2, C5776M c5776m, InterfaceC21222a interfaceC21222a, int i10) {
                str = (i10 & 4) != 0 ? null : str;
                z10 = (i10 & 8) != 0 ? true : z10;
                str2 = (i10 & 16) != 0 ? null : str2;
                c5776m = (i10 & 32) != 0 ? null : c5776m;
                boolean z11 = (i10 & 64) == 0;
                boolean z12 = (i10 & 128) == 0;
                boolean z13 = (i10 & 256) == 0;
                interfaceC21222a = (i10 & 512) != 0 ? null : interfaceC21222a;
                C19981l.m26525g(title, "title");
                this.f51321b = title;
                this.f51322c = str;
                this.f51323d = z10;
                this.f51324e = str2;
                this.f51325f = c5776m;
                this.f51326g = z11;
                this.f51327h = z12;
                this.f51328i = z13;
                this.f51329j = interfaceC21222a;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51321b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C26191b)) {
                    return false;
                }
                C26191b c26191b = (C26191b) obj;
                return C19981l.m26521c(this.f51321b, c26191b.f51321b) && C19981l.m26521c(this.f51322c, c26191b.f51322c) && this.f51323d == c26191b.f51323d && C19981l.m26521c(this.f51324e, c26191b.f51324e) && C19981l.m26521c(this.f51325f, c26191b.f51325f) && this.f51326g == c26191b.f51326g && this.f51327h == c26191b.f51327h && this.f51328i == c26191b.f51328i;
            }

            public final int hashCode() {
                Boolean bool = Boolean.FALSE;
                Boolean boolValueOf = Boolean.valueOf(this.f51323d);
                Boolean boolValueOf2 = Boolean.valueOf(this.f51326g);
                Boolean boolValueOf3 = Boolean.valueOf(this.f51327h);
                Boolean boolValueOf4 = Boolean.valueOf(this.f51328i);
                return Objects.hash(this.f51321b, bool, this.f51322c, boolValueOf, this.f51324e, this.f51325f, boolValueOf2, boolValueOf3, boolValueOf4);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends b {

            /* JADX INFO: renamed from: b */
            public final String f51330b;

            /* JADX INFO: renamed from: c */
            public final String f51331c;

            /* JADX INFO: renamed from: d */
            public final boolean f51332d;

            /* JADX INFO: renamed from: e */
            public final String f51333e;

            /* JADX INFO: renamed from: f */
            public final C5776M f51334f;

            /* JADX INFO: renamed from: g */
            public final boolean f51335g;

            /* JADX INFO: renamed from: h */
            public final boolean f51336h;

            /* JADX INFO: renamed from: i */
            public final InterfaceC21233l<Boolean, Unit> f51337i;

            public c() {
                throw null;
            }

            public c(String str, String str2, String str3, C5776M c5776m, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, int i10) {
                str2 = (i10 & 4) != 0 ? null : str2;
                str3 = (i10 & 16) != 0 ? null : str3;
                c5776m = (i10 & 32) != 0 ? null : c5776m;
                this.f51330b = str;
                this.f51331c = str2;
                this.f51332d = true;
                this.f51333e = str3;
                this.f51334f = c5776m;
                this.f51335g = z10;
                this.f51336h = z11;
                this.f51337i = interfaceC21233l;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51330b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return C19981l.m26521c(this.f51330b, cVar.f51330b) && C19981l.m26521c(this.f51331c, cVar.f51331c) && this.f51332d == cVar.f51332d && C19981l.m26521c(this.f51333e, cVar.f51333e) && C19981l.m26521c(this.f51334f, cVar.f51334f) && this.f51335g == cVar.f51335g && this.f51336h == cVar.f51336h;
            }

            public final int hashCode() {
                Boolean bool = Boolean.FALSE;
                Boolean boolValueOf = Boolean.valueOf(this.f51332d);
                Boolean boolValueOf2 = Boolean.valueOf(this.f51335g);
                Boolean boolValueOf3 = Boolean.valueOf(this.f51336h);
                return Objects.hash(this.f51330b, bool, this.f51331c, boolValueOf, this.f51333e, this.f51334f, boolValueOf2, boolValueOf3);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends b {

            /* JADX INFO: renamed from: b */
            public final int f51338b;

            /* JADX INFO: renamed from: c */
            public final String f51339c;

            /* JADX INFO: renamed from: d */
            public final String f51340d;

            /* JADX INFO: renamed from: e */
            public final boolean f51341e;

            /* JADX INFO: renamed from: f */
            public final List<C5780Q> f51342f;

            /* JADX INFO: renamed from: g */
            public final C19980k f51343g;

            /* JADX WARN: Multi-variable type inference failed */
            public d(int i10, String str, String str2, boolean z10, List<C5780Q> entries, InterfaceC21233l<? super Integer, Unit> interfaceC21233l) {
                C19981l.m26525g(entries, "entries");
                this.f51338b = i10;
                this.f51339c = str;
                this.f51340d = str2;
                this.f51341e = z10;
                this.f51342f = entries;
                this.f51343g = (C19980k) interfaceC21233l;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51339c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                if (this.f51338b == dVar.f51338b) {
                    if (C19981l.m26521c(this.f51339c, dVar.f51339c)) {
                        if (C19981l.m26521c(this.f51340d, dVar.f51340d)) {
                            if (this.f51341e == dVar.f51341e && C19981l.m26521c(this.f51342f, dVar.f51342f)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(Integer.valueOf(this.f51338b), this.f51339c, this.f51340d, Boolean.valueOf(this.f51341e), this.f51342f);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends b {
            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return null;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                ((f) obj).getClass();
                return true;
            }

            public final int hashCode() {
                throw null;
            }

            public final String toString() {
                return "ListPreference(value=null, title=null, summary=null, enabled=false, entries=null)";
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$g */
        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends b {

            /* JADX INFO: renamed from: b */
            public final String f51349b;

            /* JADX INFO: renamed from: c */
            public final boolean f51350c;

            /* JADX INFO: renamed from: d */
            public final String f51351d;

            /* JADX INFO: renamed from: e */
            public final boolean f51352e;

            /* JADX INFO: renamed from: f */
            public final boolean f51353f;

            /* JADX INFO: renamed from: g */
            public final InterfaceC21222a<Unit> f51354g;

            public g() {
                throw null;
            }

            public g(String title, boolean z10, String str, boolean z11, boolean z12, InterfaceC21222a interfaceC21222a, int i10) {
                str = (i10 & 4) != 0 ? null : str;
                z11 = (i10 & 8) != 0 ? true : z11;
                z12 = (i10 & 16) != 0 ? true : z12;
                C19981l.m26525g(title, "title");
                this.f51349b = title;
                this.f51350c = z10;
                this.f51351d = str;
                this.f51352e = z11;
                this.f51353f = z12;
                this.f51354g = interfaceC21222a;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51349b;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b.b
            /* JADX INFO: renamed from: b */
            public final boolean mo19120b() {
                return this.f51353f;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                if (C19981l.m26521c(this.f51349b, gVar.f51349b)) {
                    if (this.f51350c == gVar.f51350c) {
                        if (C19981l.m26521c(this.f51351d, gVar.f51351d)) {
                            if (this.f51352e == gVar.f51352e) {
                                if (this.f51353f == gVar.f51353f) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(this.f51349b, Boolean.valueOf(this.f51350c), this.f51351d, Boolean.valueOf(this.f51352e), Boolean.valueOf(this.f51353f));
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$h */
        /* JADX INFO: compiled from: MusicApp */
        public static final class h extends b {

            /* JADX INFO: renamed from: b */
            public final int f51355b;

            /* JADX INFO: renamed from: c */
            public final String f51356c;

            /* JADX INFO: renamed from: d */
            public final boolean f51357d;

            /* JADX INFO: renamed from: e */
            public final boolean f51358e;

            /* JADX INFO: renamed from: f */
            public final C23535f f51359f;

            /* JADX INFO: renamed from: g */
            public final String f51360g;

            /* JADX INFO: renamed from: h */
            public final String f51361h;

            /* JADX INFO: renamed from: i */
            public final String f51362i;

            /* JADX INFO: renamed from: j */
            public final String f51363j;

            /* JADX INFO: renamed from: k */
            public final InterfaceC21233l<Integer, Unit> f51364k;

            public h() {
                throw null;
            }

            public h(int i10, C23535f c23535f, String str, String str2, String str3, String str4, CrossfadeSettingsViewModel.C15028b c15028b) {
                this.f51355b = i10;
                this.f51356c = "";
                this.f51357d = true;
                this.f51358e = true;
                this.f51359f = c23535f;
                this.f51360g = str;
                this.f51361h = str2;
                this.f51362i = str3;
                this.f51363j = str4;
                this.f51364k = c15028b;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51356c;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b.b
            /* JADX INFO: renamed from: b */
            public final boolean mo19120b() {
                return this.f51358e;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return this.f51355b == hVar.f51355b && C19981l.m26521c(this.f51356c, hVar.f51356c) && this.f51357d == hVar.f51357d && this.f51358e == hVar.f51358e && C19981l.m26521c(this.f51359f, hVar.f51359f) && C19981l.m26521c(this.f51360g, hVar.f51360g) && C19981l.m26521c(this.f51361h, hVar.f51361h) && C19981l.m26521c(this.f51362i, hVar.f51362i) && C19981l.m26521c(this.f51363j, hVar.f51363j);
            }

            public final int hashCode() {
                return Objects.hash(Integer.valueOf(this.f51355b), this.f51356c, null, Boolean.valueOf(this.f51357d), Boolean.valueOf(this.f51358e), this.f51359f, this.f51360g, this.f51361h, this.f51362i, this.f51363j);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$i */
        /* JADX INFO: compiled from: MusicApp */
        public static final class i extends b {

            /* JADX INFO: renamed from: b */
            public final C5777N<Boolean> f51365b;

            /* JADX INFO: renamed from: c */
            public final String f51366c;

            /* JADX INFO: renamed from: d */
            public final String f51367d;

            /* JADX INFO: renamed from: e */
            public final boolean f51368e;

            /* JADX INFO: renamed from: f */
            public final InterfaceC21233l<Boolean, Unit> f51369f;

            public i() {
                throw null;
            }

            public i(C5777N c5777n, String str, String str2, InterfaceC21233l onValueChanged, int i10) {
                str2 = (i10 & 4) != 0 ? null : str2;
                onValueChanged = (i10 & 16) != 0 ? new C2089Y0(4) : onValueChanged;
                C19981l.m26525g(onValueChanged, "onValueChanged");
                this.f51365b = c5777n;
                this.f51366c = str;
                this.f51367d = str2;
                this.f51368e = true;
                this.f51369f = onValueChanged;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51366c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                return C19981l.m26521c(this.f51365b, iVar.f51365b) && C19981l.m26521c(this.f51366c, iVar.f51366c) && C19981l.m26521c(this.f51367d, iVar.f51367d) && this.f51368e == iVar.f51368e;
            }

            public final int hashCode() {
                Boolean boolValueOf = Boolean.valueOf(this.f51368e);
                return Objects.hash(this.f51365b, this.f51366c, this.f51367d, boolValueOf);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$j */
        /* JADX INFO: compiled from: MusicApp */
        public static final class j extends b {

            /* JADX INFO: renamed from: b */
            public final String f51370b;

            /* JADX INFO: renamed from: c */
            public final String f51371c;

            /* JADX INFO: renamed from: d */
            public final boolean f51372d;

            public j(String str, String str2, int i10) {
                str2 = (i10 & 4) != 0 ? null : str2;
                this.f51370b = str;
                this.f51371c = str2;
                this.f51372d = true;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51370b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof j)) {
                    return false;
                }
                j jVar = (j) obj;
                jVar.getClass();
                return C19981l.m26521c(this.f51370b, jVar.f51370b) && C19981l.m26521c(this.f51371c, jVar.f51371c) && this.f51372d == jVar.f51372d;
            }

            public final int hashCode() {
                int iHashCode = this.f51370b.hashCode() * 31;
                String str = this.f51371c;
                return Boolean.hashCode(this.f51372d) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("TextPreference(value=null, title=");
                sb2.append(this.f51370b);
                sb2.append(", summary=");
                sb2.append(this.f51371c);
                sb2.append(", enabled=");
                return C2501h.m3991b(sb2, this.f51372d, ")");
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean mo19120b() {
            return this.f51312a;
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends b {

            /* JADX INFO: renamed from: b */
            public final boolean f51344b;

            /* JADX INFO: renamed from: c */
            public final String f51345c;

            /* JADX INFO: renamed from: d */
            public final String f51346d;

            /* JADX INFO: renamed from: e */
            public final boolean f51347e;

            /* JADX INFO: renamed from: f */
            public final InterfaceC21233l<Boolean, Unit> f51348f;

            /* JADX WARN: Multi-variable type inference failed */
            public e(boolean z10, String title, String str, boolean z11, InterfaceC21233l<? super Boolean, Unit> onValueChanged) {
                C19981l.m26525g(title, "title");
                C19981l.m26525g(onValueChanged, "onValueChanged");
                this.f51344b = z10;
                this.f51345c = title;
                this.f51346d = str;
                this.f51347e = z11;
                this.f51348f = onValueChanged;
            }

            @Override // com.apple.android.music.settings2.model.AbstractC15100b
            /* JADX INFO: renamed from: a */
            public final String mo19119a() {
                return this.f51345c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                if (this.f51344b == eVar.f51344b) {
                    if (C19981l.m26521c(this.f51345c, eVar.f51345c)) {
                        if (C19981l.m26521c(this.f51346d, eVar.f51346d)) {
                            if (this.f51347e == eVar.f51347e) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(Boolean.valueOf(this.f51344b), this.f51345c, this.f51346d, Boolean.valueOf(this.f51347e));
            }

            public /* synthetic */ e(boolean z10, String str, String str2, boolean z11, InterfaceC21233l interfaceC21233l, int i10) {
                this(z10, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? true : z11, interfaceC21233l);
            }
        }
    }
}
