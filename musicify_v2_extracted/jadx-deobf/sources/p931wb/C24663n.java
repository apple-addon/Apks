package p931wb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24663n implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final String f84116a;

    /* JADX INFO: renamed from: b */
    public final String f84117b;

    public C24663n() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) throws IOException {
        C24662m c24662m;
        if (abstractC18775c instanceof C24662m) {
            c24662m = (C24662m) abstractC18775c;
            int i10 = c24662m.f84115d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24662m.f84115d = i10 - Integer.MIN_VALUE;
            } else {
                c24662m = new C24662m(this, abstractC18775c);
            }
        } else {
            c24662m = new C24662m(this, abstractC18775c);
        }
        Object objM29616a = c24662m.f84113b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24662m.f84115d;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            String str = this.f84116a;
            if (str != null) {
                Objects.toString(c25081a.f85583a.getUri());
                AbstractC23310c.a aVar = new AbstractC23310c.a();
                aVar.m29623f(str);
                C23309b c23309bM29618a = aVar.m29618a();
                c24662m.f84112a = this;
                c24662m.f84115d = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c24662m);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
            }
            String str2 = this.f84117b;
            return InterfaceC25084d.a.Success;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c24662m.f84112a;
        C8541r.m11034b(objM29616a);
        String str3 = this.f84117b;
        return InterfaceC25084d.a.Success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24663n.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.GoToButtonAction");
        return C19981l.m26521c(this.f84116a, ((C24663n) obj).f84116a);
    }

    public final int hashCode() {
        String str = this.f84116a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.GoToButton;
    }

    public C24663n(String str) {
        this.f84116a = str;
        this.f84117b = C24663n.class.getSimpleName();
    }
}
