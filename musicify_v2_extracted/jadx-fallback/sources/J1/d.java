package J1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends android.text.style.CharacterStyle implements android.text.style.UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V0.d0 f7858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f7859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f7860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.M f7861d;

    public d(V0.d0 r3, float r4) {
            r2 = this;
            r2.<init>()
            r2.f7858a = r3
            r2.f7859b = r4
            U0.f r3 = new U0.f
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r3.<init>(r0)
            z0.C0 r3 = C4.f.h(r3)
            r2.f7860c = r3
            Aa.e r3 = new Aa.e
            r4 = 2
            r3.<init>(r2, r4)
            z0.M r3 = C4.f.f(r3)
            r2.f7861d = r3
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            float r0 = r1.f7859b
            Fi.i.k(r2, r0)
            z0.M r1 = r1.f7861d
            java.lang.Object r1 = r1.getValue()
            android.graphics.Shader r1 = (android.graphics.Shader) r1
            r2.setShader(r1)
            return
    }
}
