package p593d2;

import java.util.ArrayList;
import p573c2.C10111e;
import p573c2.C10112f;

/* JADX INFO: renamed from: d2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18033b {

    /* JADX INFO: renamed from: a */
    public final ArrayList<C10111e> f58009a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final a f58010b = new a();

    /* JADX INFO: renamed from: c */
    public final C10112f f58011c;

    /* JADX INFO: renamed from: d2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C10111e.b f58012a;

        /* JADX INFO: renamed from: b */
        public C10111e.b f58013b;

        /* JADX INFO: renamed from: c */
        public int f58014c;

        /* JADX INFO: renamed from: d */
        public int f58015d;

        /* JADX INFO: renamed from: e */
        public int f58016e;

        /* JADX INFO: renamed from: f */
        public int f58017f;

        /* JADX INFO: renamed from: g */
        public int f58018g;

        /* JADX INFO: renamed from: h */
        public boolean f58019h;

        /* JADX INFO: renamed from: i */
        public boolean f58020i;

        /* JADX INFO: renamed from: j */
        public int f58021j;
    }

    /* JADX INFO: renamed from: d2.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo8842a();

        /* JADX INFO: renamed from: b */
        void mo8843b(C10111e c10111e, a aVar);
    }

    public C18033b(C10112f c10112f) {
        this.f58011c = c10112f;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m24019a(int i10, C10111e c10111e, b bVar) {
        C10111e.b[] bVarArr = c10111e.f36987V;
        C10111e.b bVar2 = bVarArr[0];
        a aVar = this.f58010b;
        aVar.f58012a = bVar2;
        aVar.f58013b = bVarArr[1];
        aVar.f58014c = c10111e.m14551v();
        aVar.f58015d = c10111e.m14547p();
        aVar.f58020i = false;
        aVar.f58021j = i10;
        C10111e.b bVar3 = aVar.f58012a;
        C10111e.b bVar4 = C10111e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar3 == bVar4;
        boolean z11 = aVar.f58013b == bVar4;
        boolean z12 = z10 && c10111e.f36991Z > 0.0f;
        boolean z13 = z11 && c10111e.f36991Z > 0.0f;
        int[] iArr = c10111e.f37032u;
        if (z12 && iArr[0] == 4) {
            aVar.f58012a = C10111e.b.FIXED;
        }
        if (z13 && iArr[1] == 4) {
            aVar.f58013b = C10111e.b.FIXED;
        }
        bVar.mo8843b(c10111e, aVar);
        c10111e.m14535W(aVar.f58016e);
        c10111e.m14530R(aVar.f58017f);
        c10111e.f36971F = aVar.f58019h;
        c10111e.m14526N(aVar.f58018g);
        aVar.f58021j = 0;
        return aVar.f58020i;
    }

    /* JADX INFO: renamed from: b */
    public final void m24020b(C10112f c10112f, int i10, int i11, int i12) {
        c10112f.getClass();
        int i13 = c10112f.f37001e0;
        int i14 = c10112f.f37003f0;
        c10112f.f37001e0 = 0;
        c10112f.f37003f0 = 0;
        c10112f.m14535W(i11);
        c10112f.m14530R(i12);
        if (i13 < 0) {
            c10112f.f37001e0 = 0;
        } else {
            c10112f.f37001e0 = i13;
        }
        if (i14 < 0) {
            c10112f.f37003f0 = 0;
        } else {
            c10112f.f37003f0 = i14;
        }
        C10112f c10112f2 = this.f58011c;
        c10112f2.f37059y0 = i10;
        c10112f2.mo14557Z();
    }

    /* JADX INFO: renamed from: c */
    public final void m24021c(C10112f c10112f) {
        ArrayList<C10111e> arrayList = this.f58009a;
        arrayList.clear();
        int size = c10112f.f37125v0.size();
        for (int i10 = 0; i10 < size; i10++) {
            C10111e c10111e = c10112f.f37125v0.get(i10);
            C10111e.b[] bVarArr = c10111e.f36987V;
            C10111e.b bVar = bVarArr[0];
            C10111e.b bVar2 = C10111e.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 || bVarArr[1] == bVar2) {
                arrayList.add(c10111e);
            }
        }
        c10112f.f37058x0.f58025b = true;
    }
}
