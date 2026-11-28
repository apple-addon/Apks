package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9390I {

    /* JADX INFO: renamed from: a */
    public final b f33573a;

    /* JADX INFO: renamed from: b */
    public final a f33574b;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f33575a;

        /* JADX INFO: renamed from: b */
        public int f33576b;

        /* JADX INFO: renamed from: c */
        public int f33577c;

        /* JADX INFO: renamed from: d */
        public int f33578d;

        /* JADX INFO: renamed from: e */
        public int f33579e;

        /* JADX INFO: renamed from: a */
        public final boolean m13371a() {
            int i10;
            int i11;
            int i12;
            int i13 = this.f33575a;
            int i14 = 2;
            if ((i13 & 7) != 0) {
                int i15 = this.f33578d;
                int i16 = this.f33576b;
                if (i15 > i16) {
                    i12 = 1;
                } else {
                    i12 = i15 == i16 ? 2 : 4;
                }
                if ((i12 & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 112) != 0) {
                int i17 = this.f33578d;
                int i18 = this.f33577c;
                if (i17 > i18) {
                    i11 = 1;
                } else {
                    i11 = i17 == i18 ? 2 : 4;
                }
                if (((i11 << 4) & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 1792) != 0) {
                int i19 = this.f33579e;
                int i20 = this.f33576b;
                if (i19 > i20) {
                    i10 = 1;
                } else {
                    i10 = i19 == i20 ? 2 : 4;
                }
                if (((i10 << 8) & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 28672) != 0) {
                int i21 = this.f33579e;
                int i22 = this.f33577c;
                if (i21 > i22) {
                    i14 = 1;
                } else if (i21 != i22) {
                    i14 = 4;
                }
                if (((i14 << 12) & i13) == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        int mo13372a(View view);

        /* JADX INFO: renamed from: b */
        int mo13373b();

        /* JADX INFO: renamed from: c */
        int mo13374c();

        /* JADX INFO: renamed from: d */
        View mo13375d(int i10);

        /* JADX INFO: renamed from: e */
        int mo13376e(View view);
    }

    public C9390I(b bVar) {
        this.f33573a = bVar;
        a aVar = new a();
        aVar.f33575a = 0;
        this.f33574b = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final View m13369a(int i10, int i11, int i12, int i13) {
        b bVar = this.f33573a;
        int iMo13373b = bVar.mo13373b();
        int iMo13374c = bVar.mo13374c();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewMo13375d = bVar.mo13375d(i10);
            int iMo13372a = bVar.mo13372a(viewMo13375d);
            int iMo13376e = bVar.mo13376e(viewMo13375d);
            a aVar = this.f33574b;
            aVar.f33576b = iMo13373b;
            aVar.f33577c = iMo13374c;
            aVar.f33578d = iMo13372a;
            aVar.f33579e = iMo13376e;
            if (i12 != 0) {
                aVar.f33575a = i12;
                if (aVar.m13371a()) {
                    return viewMo13375d;
                }
            }
            if (i13 != 0) {
                aVar.f33575a = i13;
                if (aVar.m13371a()) {
                    view = viewMo13375d;
                }
            }
            i10 += i14;
        }
        return view;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13370b(View view) {
        b bVar = this.f33573a;
        int iMo13373b = bVar.mo13373b();
        int iMo13374c = bVar.mo13374c();
        int iMo13372a = bVar.mo13372a(view);
        int iMo13376e = bVar.mo13376e(view);
        a aVar = this.f33574b;
        aVar.f33576b = iMo13373b;
        aVar.f33577c = iMo13374c;
        aVar.f33578d = iMo13372a;
        aVar.f33579e = iMo13376e;
        aVar.f33575a = 24579;
        return aVar.m13371a();
    }
}
