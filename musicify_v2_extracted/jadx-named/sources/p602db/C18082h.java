package p602db;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: db.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C18082h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f58227a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f58228b;

    public /* synthetic */ C18082h(String str, int i10) {
        this.f58227a = i10;
        this.f58228b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String str = this.f58228b;
        switch (this.f58227a) {
            case 0:
                return Boolean.valueOf(C19981l.m26521c(((C18078d) obj).f58212a, str));
            default:
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                ((InterfaceC24253L) obj).mo11527d(C24245D.f81884L, str);
                return Unit.f64582a;
        }
    }
}
