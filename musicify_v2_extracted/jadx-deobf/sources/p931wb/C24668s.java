package p931wb;

import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p137G7.C1573a;
import p306Oc.C4446c;
import p952xb.C25081a;
import p952xb.InterfaceC25084d;

/* JADX INFO: renamed from: wb.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24668s implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final String f84127a;

    public C24668s(String str) {
        this.f84127a = str;
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        C4446c.m6770h().m26780e();
        String str = this.f84127a;
        SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
        StoreListener.m19378b(new C1573a(14, str, false));
        return InterfaceC25084d.a.Success;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24668s.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type com.apple.android.music.storeapi.protocolactions.OpenUrlAction");
        return C19981l.m26521c(this.f84127a, ((C24668s) obj).f84127a);
    }

    public final int hashCode() {
        return this.f84127a.hashCode();
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.OpenURL;
    }
}
