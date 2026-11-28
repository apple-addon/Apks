package p931wb;

import ai.C8535l;
import ai.C8541r;
import ai.C8543t;
import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import p035Bd.C0354c;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p306Oc.C4446c;
import p389Sb.C5831B1;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p779nb.AbstractC20779a;
import p883tb.C23314g;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24671v implements InterfaceC25084d {

    /* JADX INFO: renamed from: b */
    public static final C8543t f84129b = C8535l.m11031b(new C5831B1(4));

    /* JADX INFO: renamed from: a */
    public final String f84130a;

    /* JADX INFO: renamed from: wb.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            if (response.getStatusCode() == 403 || response.getStatusCode() == 401) {
                String str = response.getHeaders().get(AppleHeaderName.XAppleFPDIAction);
                String str2 = response.getHeaders().get(AppleHeaderName.XAppleAllowAuthTypes);
                if (str2 == null) {
                    str2 = "";
                }
                if (str == null || response.getStatusCode() == 401) {
                    return C0354c.m568l(new C24671v(str2));
                }
            }
            return C10085x.f36819a;
        }
    }

    /* JADX INFO: renamed from: wb.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f84131a = new AtomicBoolean(false);
    }

    public C24671v(String str) {
        this.f84130a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        C24673x c24673x;
        if (abstractC18775c instanceof C24673x) {
            c24673x = (C24673x) abstractC18775c;
            int i10 = c24673x.f84138d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24673x.f84138d = i10 - Integer.MIN_VALUE;
            } else {
                c24673x = new C24673x(this, abstractC18775c);
            }
        } else {
            c24673x = new C24673x(this, abstractC18775c);
        }
        Object obj = c24673x.f84136b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24673x.f84138d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            b bVar = (b) f84129b.getValue();
            String str = this.f84130a;
            c24673x.f84135a = c25081a;
            c24673x.f84138d = 1;
            if (bVar.f84131a.compareAndSet(false, true)) {
                try {
                    C7858c c7858c = C4087Y.f13770a;
                    C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b.plus(C1725p.m2943c())), null, null, new C24672w(str, bVar, null), 3);
                } catch (Exception e10) {
                    e10.getMessage();
                    C4446c.m6770h().m26780e().mo24814b(AbstractC20779a.a.Completed);
                }
            }
            if (Unit.f64582a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c25081a = c24673x.f84135a;
            C8541r.m11034b(obj);
        }
        C23314g c23314g = c25081a.f85586d;
        if (c23314g == null) {
            return InterfaceC25084d.a.ReExecute;
        }
        throw c23314g;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.OpenURL;
    }
}
