package p931wb;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.utils.C15519S;
import com.apple.android.music.utils.C15532W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p306Oc.C4446c;
import p456Vi.C7263n;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24667r implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final String f84125a;

    /* JADX INFO: renamed from: b */
    public final String f84126b = C24667r.class.getSimpleName();

    public C24667r(String str) {
        this.f84125a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) throws Throwable {
        C24665p c24665p;
        if (abstractC18775c instanceof C24665p) {
            c24665p = (C24665p) abstractC18775c;
            int i10 = c24665p.f84122d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24665p.f84122d = i10 - Integer.MIN_VALUE;
            } else {
                c24665p = new C24665p(this, abstractC18775c);
            }
        } else {
            c24665p = new C24665p(this, abstractC18775c);
        }
        Object objM6244r = c24665p.f84120b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24665p.f84122d;
        if (i11 == 0) {
            C8541r.m11034b(objM6244r);
            C4446c.m6770h().m26780e();
            c24665p.f84119a = this;
            c24665p.f84122d = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(c24665p));
            c4111l.m6245s();
            c4111l.m6247u(new C7263n(this, 1));
            C15532W.m19381a(new C15519S(this.f84125a, new C24666q(this, c4111l)));
            objM6244r = c4111l.m6244r();
            if (objM6244r == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c24665p.f84119a;
            C8541r.m11034b(objM6244r);
        }
        InterfaceC25084d.a aVar = (InterfaceC25084d.a) objM6244r;
        String str = this.f84126b;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24667r.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.OpenCommerceUrlAction");
        return C19981l.m26521c(this.f84125a, ((C24667r) obj).f84125a);
    }

    public final int hashCode() {
        return this.f84125a.hashCode();
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.OpenCommerceURL;
    }
}
