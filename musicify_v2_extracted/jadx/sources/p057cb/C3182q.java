package p057cb;

import Gj.B;
import java.util.Locale;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: cb.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3182q implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37106a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f37107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f37109d;

    public /* synthetic */ C3182q(l lVar, p pVar, String str) {
        this.f37107b = lVar;
        this.f37108c = pVar;
        this.f37109d = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String newValue = (String) obj;
        switch (this.f37106a) {
            case 0:
                kotlin.jvm.internal.l.g(newValue, "newValue");
                String lowerCase = newValue.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                StringBuilder sb2 = new StringBuilder();
                int length = lowerCase.length();
                for (int i10 = 0; i10 < length; i10++) {
                    char cCharAt = lowerCase.charAt(i10);
                    if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                        sb2.append(cCharAt);
                    }
                }
                String strQ0 = B.q0(32, sb2.toString());
                this.f37107b.invoke(strQ0);
                ((p) this.f37108c).invoke(Boolean.valueOf(((String) this.f37109d).length() > 0), Boolean.valueOf(strQ0.length() > 0));
                break;
            default:
                kotlin.jvm.internal.l.g(newValue, "newVal");
                ((InterfaceC7000t0) this.f37108c).setValue(newValue);
                ((InterfaceC7000t0) this.f37109d).setValue(newValue);
                this.f37107b.invoke(newValue);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3182q(l lVar, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f37108c = interfaceC7000t0;
        this.f37109d = interfaceC7000t1;
        this.f37107b = lVar;
    }
}
