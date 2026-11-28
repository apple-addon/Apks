package Sb;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import p221k8.C5196i1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2308w2 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20529a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f20530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f20532d;

    public /* synthetic */ C2308w2(List list, Serializable serializable, p308oi.l lVar, int i10) {
        this.f20531c = list;
        this.f20532d = serializable;
        this.f20530b = lVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20529a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                C2315x2.a((List) this.f20531c, this.f20532d, this.f20530b, interfaceC6988n, iM);
                break;
            default:
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                C5196i1.c(this.f20530b, (p200j8.C) this.f20531c, (ConcertHubLocationPickerFragment.c) this.f20532d, interfaceC6988n, iM2);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C2308w2(p308oi.l lVar, p200j8.C c10, ConcertHubLocationPickerFragment.c cVar, int i10) {
        this.f20530b = lVar;
        this.f20531c = c10;
        this.f20532d = cVar;
    }
}
