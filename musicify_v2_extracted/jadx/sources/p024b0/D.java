package p024b0;

import E1.L;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;
import p506z0.D1;
import p506z0.InterfaceC7000t0;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34188c;

    public /* synthetic */ D(Object obj, int i10, Object obj2) {
        this.f34186a = i10;
        this.f34187b = obj;
        this.f34188c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f34186a) {
            case 0:
                L l = (L) this.f34187b;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) this.f34188c;
                if (W.c(l.f3072b, ((L) interfaceC7000t0.getValue()).f3072b)) {
                    if (!l.c(l.f3073c, ((L) interfaceC7000t0.getValue()).f3073c)) {
                        interfaceC7000t0.setValue(l);
                    }
                } else {
                    interfaceC7000t0.setValue(l);
                }
                return Unit.f62964a;
            case 1:
                ((p308oi.l) this.f34187b).invoke((MediaEntity) this.f34188c);
                return Unit.f62964a;
            default:
                return Float.valueOf(((Number) ((D1) this.f34188c).getValue()).floatValue() * ((Number) ((D1) this.f34187b).getValue()).floatValue());
        }
    }
}
