package Sb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Pair;
import kotlin.Unit;
import p242la.C5328d;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class U1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19846c;

    public /* synthetic */ U1(Object obj, int i10, Object obj2) {
        this.f19844a = i10;
        this.f19845b = obj;
        this.f19846c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() throws Exception {
        switch (this.f19844a) {
            case 0:
                Rb.q qVar = (Rb.q) ((InterfaceC7000t0) this.f19845b).getValue();
                Boolean bool = (Boolean) ((p506z0.D1) this.f19846c).getValue();
                bool.getClass();
                return new Pair(qVar, bool);
            case 1:
                ((C5328d) this.f19845b).f63895d.invoke((MediaEntity) this.f19846c);
                return Unit.f62964a;
            default:
                ((p308oi.l) this.f19845b).invoke(new y7.H.d(((D7.h) this.f19846c).f2691a));
                return Unit.f62964a;
        }
    }
}
