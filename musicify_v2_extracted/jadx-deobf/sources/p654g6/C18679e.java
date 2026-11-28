package p654g6;

import android.graphics.Bitmap;
import java.util.Map;
import p108F.C1228w;
import p775n6.C20752a;

/* JADX INFO: renamed from: g6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18679e implements InterfaceC18681g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18682h f60194a;

    /* JADX INFO: renamed from: b */
    public final b f60195b;

    /* JADX INFO: renamed from: g6.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Bitmap f60196a;

        /* JADX INFO: renamed from: b */
        public final Map<String, Object> f60197b;

        /* JADX INFO: renamed from: c */
        public final int f60198c;

        public a(Bitmap bitmap, Map<String, ? extends Object> map, int i10) {
            this.f60196a = bitmap;
            this.f60197b = map;
            this.f60198c = i10;
        }
    }

    /* JADX INFO: renamed from: g6.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C1228w<InterfaceC18676b.a, a> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C18679e f60199g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, C18679e c18679e) {
            super(i10);
            this.f60199g = c18679e;
        }

        @Override // p108F.C1228w
        /* JADX INFO: renamed from: b */
        public final void mo2134b(Object obj, Object obj2, Object obj3) {
            a aVar = (a) obj2;
            this.f60199g.f60194a.mo24811c((InterfaceC18676b.a) obj, aVar.f60196a, aVar.f60197b, aVar.f60198c);
        }

        @Override // p108F.C1228w
        /* JADX INFO: renamed from: g */
        public final int mo2139g(InterfaceC18676b.a aVar, a aVar2) {
            return aVar2.f60198c;
        }
    }

    public C18679e(int i10, InterfaceC18682h interfaceC18682h) {
        this.f60194a = interfaceC18682h;
        this.f60195b = new b(i10, this);
    }

    @Override // p654g6.InterfaceC18681g
    /* JADX INFO: renamed from: a */
    public final void mo24800a(int i10) {
        int i11;
        if (i10 >= 40) {
            this.f60195b.m2141i(-1);
            return;
        }
        if (10 > i10 || i10 >= 20) {
            return;
        }
        b bVar = this.f60195b;
        synchronized (bVar.f3691c) {
            i11 = bVar.f3692d;
        }
        bVar.m2141i(i11 / 2);
    }

    @Override // p654g6.InterfaceC18681g
    /* JADX INFO: renamed from: b */
    public final InterfaceC18676b.b mo24801b(InterfaceC18676b.a aVar) {
        a aVarM2135c = this.f60195b.m2135c(aVar);
        if (aVarM2135c != null) {
            return new InterfaceC18676b.b(aVarM2135c.f60196a, aVarM2135c.f60197b);
        }
        return null;
    }

    @Override // p654g6.InterfaceC18681g
    /* JADX INFO: renamed from: c */
    public final void mo24802c(InterfaceC18676b.a aVar, Bitmap bitmap, Map<String, ? extends Object> map) {
        int i10;
        int iM27343a = C20752a.m27343a(bitmap);
        b bVar = this.f60195b;
        synchronized (bVar.f3691c) {
            i10 = bVar.f3689a;
        }
        if (iM27343a <= i10) {
            this.f60195b.m2136d(aVar, new a(bitmap, map, iM27343a));
        } else {
            this.f60195b.m2137e(aVar);
            this.f60194a.mo24811c(aVar, bitmap, map, iM27343a);
        }
    }
}
