package p138g6;

import F.C1114w;
import android.graphics.Bitmap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f58639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f58640b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bitmap f58641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, Object> f58642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58643c;

        public a(Bitmap bitmap, Map<String, ? extends Object> map, int i10) {
            this.f58641a = bitmap;
            this.f58642b = map;
            this.f58643c = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C1114w<g6.b.a, a> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ e f58644g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, e eVar) {
            super(i10);
            this.f58644g = eVar;
        }

        @Override // F.C1114w
        public final void b(Object obj, Object obj2, Object obj3) {
            a aVar = (a) obj2;
            this.f58644g.f58639a.c((g6.b.a) obj, aVar.f58641a, aVar.f58642b, aVar.f58643c);
        }

        @Override // F.C1114w
        public final int g(g6.b.a aVar, a aVar2) {
            return aVar2.f58643c;
        }
    }

    public e(int i10, h hVar) {
        this.f58639a = hVar;
        this.f58640b = new b(i10, this);
    }

    @Override // p138g6.g
    public final void a(int i10) {
        int i11;
        if (i10 >= 40) {
            this.f58640b.i(-1);
            return;
        }
        if (10 > i10 || i10 >= 20) {
            return;
        }
        b bVar = this.f58640b;
        synchronized (bVar.f3681c) {
            i11 = bVar.f3682d;
        }
        bVar.i(i11 / 2);
    }

    @Override // p138g6.g
    public final p138g6.b.C0694b b(g6.b.a aVar) {
        a aVarC = this.f58640b.c(aVar);
        if (aVarC != null) {
            return new p138g6.b.C0694b(aVarC.f58641a, aVarC.f58642b);
        }
        return null;
    }

    @Override // p138g6.g
    public final void c(g6.b.a aVar, Bitmap bitmap, Map<String, ? extends Object> map) {
        int i10;
        int iA = p276n6.a.a(bitmap);
        b bVar = this.f58640b;
        synchronized (bVar.f3681c) {
            i10 = bVar.f3679a;
        }
        if (iA <= i10) {
            this.f58640b.d(aVar, new a(bitmap, map, iA));
        } else {
            this.f58640b.e(aVar);
            this.f58639a.c(aVar, bitmap, map, iA);
        }
    }
}
