package com.apple.android.music.settings2.model;

import F9.i;
import F9.j;
import I.Y0;
import J3.C1340h;
import O1.f;
import Sa.M;
import Sa.N;
import Sa.Q;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f49935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<AbstractC0601b> f49937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CharSequence f49938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f49940f;

        public a() {
            throw null;
        }

        public a(String title, List list, CharSequence charSequence, int i10) {
            title = (i10 & 1) != 0 ? "" : title;
            charSequence = (i10 & 8) != 0 ? null : charSequence;
            l.g(title, "title");
            this.f49935a = title;
            this.f49936b = true;
            this.f49937c = list;
            this.f49938d = charSequence;
            this.f49939e = true;
            this.f49940f = 0;
        }

        @Override // com.apple.android.music.settings2.model.b
        public final String a() {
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
            return l.c(this.f49935a, aVar.f49935a) && this.f49936b == aVar.f49936b && l.c(this.f49937c, aVar.f49937c) && l.c(this.f49938d, aVar.f49938d) && this.f49939e == aVar.f49939e && f.e(this.f49940f, aVar.f49940f);
        }

        public final int hashCode() {
            int iD = i.d(j.b(this.f49935a.hashCode() * 31, 31, this.f49936b), 31, this.f49937c);
            CharSequence charSequence = this.f49938d;
            return Float.hashCode(this.f49940f) + j.b((iD + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31, this.f49939e);
        }

        public final String toString() {
            return "PreferenceCategory(title=" + this.f49935a + ", enabled=" + this.f49936b + ", preferenceItems=" + this.f49937c + ", summary=" + ((Object) this.f49938d) + ", hasDividers=" + this.f49939e + ", dividerEndIndent=" + f.g(this.f49940f) + ")";
        }
    }

    public abstract String a();

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0601b extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49941a = true;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f49942b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f49943c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49944d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f49945e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final String f49946f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final String f49947g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final boolean f49948h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final p308oi.a<Unit> f49949i;

            public a() {
                throw null;
            }

            public a(String title, String str, String usersInitials, String str2, String str3, p308oi.a aVar, int i10) {
                str3 = (i10 & 64) != 0 ? null : str3;
                l.g(title, "title");
                l.g(usersInitials, "usersInitials");
                this.f49942b = title;
                this.f49943c = str;
                this.f49944d = true;
                this.f49945e = usersInitials;
                this.f49946f = str2;
                this.f49947g = str3;
                this.f49948h = true;
                this.f49949i = aVar;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49942b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return l.c(this.f49942b, aVar.f49942b) && l.c(this.f49943c, aVar.f49943c) && this.f49944d == aVar.f49944d && l.c(this.f49945e, aVar.f49945e) && l.c(this.f49946f, aVar.f49946f) && l.c(this.f49947g, aVar.f49947g) && this.f49948h == aVar.f49948h;
            }

            public final int hashCode() {
                Boolean bool = Boolean.FALSE;
                Boolean boolValueOf = Boolean.valueOf(this.f49944d);
                Boolean boolValueOf2 = Boolean.valueOf(this.f49948h);
                return Objects.hash(this.f49942b, bool, this.f49943c, boolValueOf, this.f49945e, this.f49946f, this.f49947g, bool, boolValueOf2, bool);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0602b extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f49950b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f49951c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49952d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f49953e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final M f49954f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final boolean f49955g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final boolean f49956h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final boolean f49957i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final p308oi.a<Unit> f49958j;

            public C0602b() {
                throw null;
            }

            public C0602b(String title, String str, boolean z10, String str2, M m10, p308oi.a aVar, int i10) {
                str = (i10 & 4) != 0 ? null : str;
                z10 = (i10 & 8) != 0 ? true : z10;
                str2 = (i10 & 16) != 0 ? null : str2;
                m10 = (i10 & 32) != 0 ? null : m10;
                boolean z11 = (i10 & 64) == 0;
                boolean z12 = (i10 & 128) == 0;
                boolean z13 = (i10 & 256) == 0;
                aVar = (i10 & 512) != 0 ? null : aVar;
                l.g(title, "title");
                this.f49950b = title;
                this.f49951c = str;
                this.f49952d = z10;
                this.f49953e = str2;
                this.f49954f = m10;
                this.f49955g = z11;
                this.f49956h = z12;
                this.f49957i = z13;
                this.f49958j = aVar;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49950b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0602b)) {
                    return false;
                }
                C0602b c0602b = (C0602b) obj;
                return l.c(this.f49950b, c0602b.f49950b) && l.c(this.f49951c, c0602b.f49951c) && this.f49952d == c0602b.f49952d && l.c(this.f49953e, c0602b.f49953e) && l.c(this.f49954f, c0602b.f49954f) && this.f49955g == c0602b.f49955g && this.f49956h == c0602b.f49956h && this.f49957i == c0602b.f49957i;
            }

            public final int hashCode() {
                Boolean bool = Boolean.FALSE;
                Boolean boolValueOf = Boolean.valueOf(this.f49952d);
                Boolean boolValueOf2 = Boolean.valueOf(this.f49955g);
                Boolean boolValueOf3 = Boolean.valueOf(this.f49956h);
                Boolean boolValueOf4 = Boolean.valueOf(this.f49957i);
                return Objects.hash(this.f49950b, bool, this.f49951c, boolValueOf, this.f49953e, this.f49954f, boolValueOf2, boolValueOf3, boolValueOf4);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f49959b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f49960c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49961d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final String f49962e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final M f49963f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final boolean f49964g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final boolean f49965h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final p308oi.l<Boolean, Unit> f49966i;

            public c() {
                throw null;
            }

            public c(String str, String str2, String str3, M m10, boolean z10, boolean z11, p308oi.l lVar, int i10) {
                str2 = (i10 & 4) != 0 ? null : str2;
                str3 = (i10 & 16) != 0 ? null : str3;
                m10 = (i10 & 32) != 0 ? null : m10;
                this.f49959b = str;
                this.f49960c = str2;
                this.f49961d = true;
                this.f49962e = str3;
                this.f49963f = m10;
                this.f49964g = z10;
                this.f49965h = z11;
                this.f49966i = lVar;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49959b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return l.c(this.f49959b, cVar.f49959b) && l.c(this.f49960c, cVar.f49960c) && this.f49961d == cVar.f49961d && l.c(this.f49962e, cVar.f49962e) && l.c(this.f49963f, cVar.f49963f) && this.f49964g == cVar.f49964g && this.f49965h == cVar.f49965h;
            }

            public final int hashCode() {
                Boolean bool = Boolean.FALSE;
                Boolean boolValueOf = Boolean.valueOf(this.f49961d);
                Boolean boolValueOf2 = Boolean.valueOf(this.f49964g);
                Boolean boolValueOf3 = Boolean.valueOf(this.f49965h);
                return Objects.hash(this.f49959b, bool, this.f49960c, boolValueOf, this.f49962e, this.f49963f, boolValueOf2, boolValueOf3);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f49967b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f49968c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f49969d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49970e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final List<Q> f49971f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final C5267k f49972g;

            /* JADX WARN: Multi-variable type inference failed */
            public d(int i10, String str, String str2, boolean z10, List<Q> entries, p308oi.l<? super Integer, Unit> lVar) {
                l.g(entries, "entries");
                this.f49967b = i10;
                this.f49968c = str;
                this.f49969d = str2;
                this.f49970e = z10;
                this.f49971f = entries;
                this.f49972g = (C5267k) lVar;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49968c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                if (this.f49967b == dVar.f49967b) {
                    if (l.c(this.f49968c, dVar.f49968c)) {
                        if (l.c(this.f49969d, dVar.f49969d)) {
                            if (this.f49970e == dVar.f49970e && l.c(this.f49971f, dVar.f49971f)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(Integer.valueOf(this.f49967b), this.f49968c, this.f49969d, Boolean.valueOf(this.f49970e), this.f49971f);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$f */
        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends AbstractC0601b {
            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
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
        public static final class g extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f49978b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f49979c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f49980d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49981e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final boolean f49982f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final p308oi.a<Unit> f49983g;

            public g() {
                throw null;
            }

            public g(String title, boolean z10, String str, boolean z11, boolean z12, p308oi.a aVar, int i10) {
                str = (i10 & 4) != 0 ? null : str;
                z11 = (i10 & 8) != 0 ? true : z11;
                z12 = (i10 & 16) != 0 ? true : z12;
                l.g(title, "title");
                this.f49978b = title;
                this.f49979c = z10;
                this.f49980d = str;
                this.f49981e = z11;
                this.f49982f = z12;
                this.f49983g = aVar;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49978b;
            }

            @Override // com.apple.android.music.settings2.model.b.AbstractC0601b
            public final boolean b() {
                return this.f49982f;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                if (l.c(this.f49978b, gVar.f49978b)) {
                    if (this.f49979c == gVar.f49979c) {
                        if (l.c(this.f49980d, gVar.f49980d)) {
                            if (this.f49981e == gVar.f49981e) {
                                if (this.f49982f == gVar.f49982f) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(this.f49978b, Boolean.valueOf(this.f49979c), this.f49980d, Boolean.valueOf(this.f49981e), Boolean.valueOf(this.f49982f));
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$h */
        /* JADX INFO: compiled from: MusicApp */
        public static final class h extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f49984b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f49985c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f49986d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49987e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final p425ui.f f49988f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final String f49989g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final String f49990h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final String f49991i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final String f49992j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final p308oi.l<Integer, Unit> f49993k;

            public h() {
                throw null;
            }

            public h(int i10, p425ui.f fVar, String str, String str2, String str3, String str4, CrossfadeSettingsViewModel.b bVar) {
                this.f49984b = i10;
                this.f49985c = "";
                this.f49986d = true;
                this.f49987e = true;
                this.f49988f = fVar;
                this.f49989g = str;
                this.f49990h = str2;
                this.f49991i = str3;
                this.f49992j = str4;
                this.f49993k = bVar;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49985c;
            }

            @Override // com.apple.android.music.settings2.model.b.AbstractC0601b
            public final boolean b() {
                return this.f49987e;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return this.f49984b == hVar.f49984b && l.c(this.f49985c, hVar.f49985c) && this.f49986d == hVar.f49986d && this.f49987e == hVar.f49987e && l.c(this.f49988f, hVar.f49988f) && l.c(this.f49989g, hVar.f49989g) && l.c(this.f49990h, hVar.f49990h) && l.c(this.f49991i, hVar.f49991i) && l.c(this.f49992j, hVar.f49992j);
            }

            public final int hashCode() {
                return Objects.hash(Integer.valueOf(this.f49984b), this.f49985c, null, Boolean.valueOf(this.f49986d), Boolean.valueOf(this.f49987e), this.f49988f, this.f49989g, this.f49990h, this.f49991i, this.f49992j);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$i */
        /* JADX INFO: compiled from: MusicApp */
        public static final class i extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final N<Boolean> f49994b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f49995c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f49996d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49997e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final p308oi.l<Boolean, Unit> f49998f;

            public i() {
                throw null;
            }

            public i(N n10, String str, String str2, p308oi.l onValueChanged, int i10) {
                str2 = (i10 & 4) != 0 ? null : str2;
                onValueChanged = (i10 & 16) != 0 ? new Y0(4) : onValueChanged;
                l.g(onValueChanged, "onValueChanged");
                this.f49994b = n10;
                this.f49995c = str;
                this.f49996d = str2;
                this.f49997e = true;
                this.f49998f = onValueChanged;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49995c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                return l.c(this.f49994b, iVar.f49994b) && l.c(this.f49995c, iVar.f49995c) && l.c(this.f49996d, iVar.f49996d) && this.f49997e == iVar.f49997e;
            }

            public final int hashCode() {
                Boolean boolValueOf = Boolean.valueOf(this.f49997e);
                return Objects.hash(this.f49994b, this.f49995c, this.f49996d, boolValueOf);
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$j */
        /* JADX INFO: compiled from: MusicApp */
        public static final class j extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f49999b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f50000c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f50001d;

            public j(String str, String str2, int i10) {
                str2 = (i10 & 4) != 0 ? null : str2;
                this.f49999b = str;
                this.f50000c = str2;
                this.f50001d = true;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49999b;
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
                return l.c(this.f49999b, jVar.f49999b) && l.c(this.f50000c, jVar.f50000c) && this.f50001d == jVar.f50001d;
            }

            public final int hashCode() {
                int iHashCode = this.f49999b.hashCode() * 31;
                String str = this.f50000c;
                return Boolean.hashCode(this.f50001d) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("TextPreference(value=null, title=");
                sb2.append(this.f49999b);
                sb2.append(", summary=");
                sb2.append(this.f50000c);
                sb2.append(", enabled=");
                return C1340h.b(sb2, this.f50001d, ")");
            }
        }

        public boolean b() {
            return this.f49941a;
        }

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.b$b$e */
        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends AbstractC0601b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f49973b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f49974c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final String f49975d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f49976e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final p308oi.l<Boolean, Unit> f49977f;

            /* JADX WARN: Multi-variable type inference failed */
            public e(boolean z10, String title, String str, boolean z11, p308oi.l<? super Boolean, Unit> onValueChanged) {
                l.g(title, "title");
                l.g(onValueChanged, "onValueChanged");
                this.f49973b = z10;
                this.f49974c = title;
                this.f49975d = str;
                this.f49976e = z11;
                this.f49977f = onValueChanged;
            }

            @Override // com.apple.android.music.settings2.model.b
            public final String a() {
                return this.f49974c;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                if (this.f49973b == eVar.f49973b) {
                    if (l.c(this.f49974c, eVar.f49974c)) {
                        if (l.c(this.f49975d, eVar.f49975d)) {
                            if (this.f49976e == eVar.f49976e) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(Boolean.valueOf(this.f49973b), this.f49974c, this.f49975d, Boolean.valueOf(this.f49976e));
            }

            public /* synthetic */ e(boolean z10, String str, String str2, boolean z11, p308oi.l lVar, int i10) {
                this(z10, str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? true : z11, lVar);
            }
        }
    }
}
