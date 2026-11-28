package p070d2;

import java.util.ArrayList;
import p048c2.e;
import p048c2.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<e> f56512a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f56513b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f56514c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e.b f56515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e.b f56516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f56517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f56518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f56519e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f56520f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f56521g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f56522h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f56523i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f56524j;
    }

    /* JADX INFO: renamed from: d2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0658b {
        void a();

        void b(e eVar, a aVar);
    }

    public b(f fVar) {
        this.f56514c = fVar;
    }

    public final boolean a(int i10, e eVar, InterfaceC0658b interfaceC0658b) {
        e.b[] bVarArr = eVar.f36422V;
        e.b bVar = bVarArr[0];
        a aVar = this.f56513b;
        aVar.f56515a = bVar;
        aVar.f56516b = bVarArr[1];
        aVar.f56517c = eVar.v();
        aVar.f56518d = eVar.p();
        aVar.f56523i = false;
        aVar.f56524j = i10;
        e.b bVar2 = aVar.f56515a;
        e.b bVar3 = e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f56516b == bVar3;
        boolean z12 = z10 && eVar.f36426Z > 0.0f;
        boolean z13 = z11 && eVar.f36426Z > 0.0f;
        int[] iArr = eVar.f36466u;
        if (z12 && iArr[0] == 4) {
            aVar.f56515a = e.b.FIXED;
        }
        if (z13 && iArr[1] == 4) {
            aVar.f56516b = e.b.FIXED;
        }
        interfaceC0658b.b(eVar, aVar);
        eVar.W(aVar.f56519e);
        eVar.R(aVar.f56520f);
        eVar.f36406F = aVar.f56522h;
        eVar.N(aVar.f56521g);
        aVar.f56524j = 0;
        return aVar.f56523i;
    }

    public final void b(f fVar, int i10, int i11, int i12) {
        fVar.getClass();
        int i13 = fVar.f36436e0;
        int i14 = fVar.f36438f0;
        fVar.f36436e0 = 0;
        fVar.f36438f0 = 0;
        fVar.W(i11);
        fVar.R(i12);
        if (i13 < 0) {
            fVar.f36436e0 = 0;
        } else {
            fVar.f36436e0 = i13;
        }
        if (i14 < 0) {
            fVar.f36438f0 = 0;
        } else {
            fVar.f36438f0 = i14;
        }
        f fVar2 = this.f56514c;
        fVar2.f36492y0 = i10;
        fVar2.Z();
    }

    public final void c(f fVar) {
        ArrayList<e> arrayList = this.f56512a;
        arrayList.clear();
        int size = fVar.f36557v0.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = fVar.f36557v0.get(i10);
            e.b[] bVarArr = eVar.f36422V;
            e.b bVar = bVarArr[0];
            e.b bVar2 = e.b.MATCH_CONSTRAINT;
            if (bVar == bVar2 || bVarArr[1] == bVar2) {
                arrayList.add(eVar);
            }
        }
        fVar.f36491x0.f56527b = true;
    }
}
