package p242la;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f63553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m2 f63555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f63557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f63558f;

    public H(boolean z10, MediaEntity mediaEntity, m2 m2Var, String str, float f10, boolean z11) {
        this.f63553a = z10;
        this.f63554b = mediaEntity;
        this.f63555c = m2Var;
        this.f63556d = str;
        this.f63557e = f10;
        this.f63558f = z11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            boolean z10 = this.f63553a;
            m2 m2Var = this.f63555c;
            if (z10) {
                interfaceC6988n2.P(441284600);
                i2 i2Var = i2.Landscape;
                I.g(this.f63557e, 3072, this.f63554b, this.f63556d, i2Var, m2Var, interfaceC6988n2);
                interfaceC6988n2.J();
            } else if (this.f63558f) {
                interfaceC6988n2.P(441289335);
                i2 i2Var2 = i2.Portrait;
                I.g(this.f63557e, 3072, this.f63554b, this.f63556d, i2Var2, m2Var, interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(441293118);
                I.e(this.f63554b, m2Var.f64076a, this.f63556d, this.f63557e, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
