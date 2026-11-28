package p221k8;

import B7.c;
import B7.f;
import H0.h;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.DataProvider;
import java.util.List;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p308oi.l;
import p308oi.p;
import p435v7.E;
import p435v7.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i2 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f62384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f62386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f62387e;

    public /* synthetic */ i2(Object obj, Object obj2, Object obj3, InterfaceC2826f interfaceC2826f, int i10, int i11) {
        this.f62383a = i11;
        this.f62384b = obj;
        this.f62385c = obj2;
        this.f62386d = obj3;
        this.f62387e = interfaceC2826f;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f62383a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = o.m(1);
                l lVar = (l) this.f62386d;
                l lVar2 = (l) this.f62387e;
                j2.a((List) this.f62384b, (DataProvider) this.f62385c, lVar, lVar2, (InterfaceC6988n) obj, iM);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM2 = o.m(3121);
                F f10 = (F) this.f62384b;
                f fVar = (f) this.f62386d;
                h hVar = (h) this.f62387e;
                E.d(f10, (c) this.f62385c, fVar, hVar, (InterfaceC6988n) obj, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
