package V;

import W.z0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import kotlin.Unit;
import p233l0.D0;
import p233l0.G0;
import p233l0.InterfaceC5296o;
import p233l0.m1;
import p242la.C5328d;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: V.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2528t implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23162c;

    public /* synthetic */ C2528t(Object obj, int i10, Object obj2) {
        this.f23160a = i10;
        this.f23161b = obj;
        this.f23162c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f23160a) {
            case 0:
                C2522m c2522m = (C2522m) ((p506z0.M) this.f23161b).getValue();
                Z z10 = (Z) this.f23162c;
                return new r(z10, c2522m, new z0((p425ui.f) z10.f23083d.f23047e.getValue(), c2522m));
            case 1:
                ((InterfaceC7000t0) this.f23162c).setValue(p042bi.z.f36260a);
                com.apple.android.music.metrics.c.h((N8.q) this.f23161b, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DELETE, "Clear", null, null, null, null, null, null, 992);
                return Unit.f62964a;
            case 2:
                m1 m1Var = (m1) this.f23161b;
                m1Var.getClass();
                p213k0.b bVarB = m1Var.f63325a.b();
                G0 g10 = (G0) m1Var.f63329e.getValue();
                D0 d10 = new D0();
                d10.f63026a = new int[30];
                StringBuilder sb2 = new StringBuilder();
                int i10 = 0;
                boolean z11 = false;
                int i11 = 0;
                while (i10 < bVarB.f61738c.length()) {
                    int iCodePointAt = Character.codePointAt(bVarB, i10);
                    int iA = ((InterfaceC5296o) this.f23162c).a(i11, iCodePointAt);
                    int iCharCount = Character.charCount(iCodePointAt);
                    if (iA != iCodePointAt) {
                        d10.c(sb2.length(), sb2.length() + iCharCount, Character.charCount(iA));
                        z11 = true;
                    }
                    sb2.appendCodePoint(iA);
                    i10 += iCharCount;
                    i11++;
                }
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                CharSequence charSequence = z11 ? string : bVarB;
                if (charSequence == bVarB) {
                    return null;
                }
                long jA = m1.a.a(bVarB.f61739d, d10, g10);
                p507z1.W w = bVarB.f61740e;
                return new m1.b(new p213k0.b(charSequence, jA, w != null ? new p507z1.W(m1.a.a(w.f86329a, d10, g10)) : null, null, null, null, 56), d10);
            case 3:
                ((C5328d) this.f23161b).f63896e.invoke((MediaEntity) this.f23162c);
                return Unit.f62964a;
            case 4:
                p458wc.b bVar = ((p381sa.l) this.f23161b).f75538d;
                if (bVar == null) {
                    kotlin.jvm.internal.l.m("groupActivities");
                    throw null;
                }
                p320pa.a aVar = (p320pa.a) this.f23162c;
                bVar.b(aVar.f68195a, aVar.f68196b, aVar.f68197c, aVar.f68198d);
                return Unit.f62964a;
            default:
                ((p308oi.l) this.f23161b).invoke(((MusicSummaries) this.f23162c).unwrapEntity());
                return Unit.f62964a;
        }
    }
}
