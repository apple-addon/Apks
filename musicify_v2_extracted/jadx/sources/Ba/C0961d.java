package Ba;

import java.util.ArrayList;
import kotlin.Unit;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0961d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1094e;

    public /* synthetic */ C0961d(Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f1090a = i11;
        this.f1091b = obj;
        this.f1092c = obj2;
        this.f1093d = obj3;
        this.f1094e = obj4;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1090a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(3079);
                ArrayList arrayList = (ArrayList) this.f1094e;
                ((C) this.f1091b).h((InterfaceC7000t0) this.f1092c, (l0) this.f1093d, arrayList, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(385);
                C5525w c5525w = (C5525w) this.f1092c;
                O0.i.a aVar = O0.i.a.f14365a;
                p220k7.b.a((p220k7.g) this.f1091b, c5525w, (N8.d) this.f1093d, (p308oi.a) this.f1094e, aVar, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
