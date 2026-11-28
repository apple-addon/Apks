package p075D9;

import com.apple.android.medialibrary.results.SVMediaError;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: D9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0827d implements InterfaceC0873e<SVMediaError> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0828e f2806a;

    public C0827d(AbstractC0828e abstractC0828e) {
        this.f2806a = abstractC0828e;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(SVMediaError sVMediaError) throws Throwable {
        SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
        SVMediaError.EnumC10513a enumC10513a = SVMediaError.EnumC10513a.NoError;
        AbstractC0828e abstractC0828e = this.f2806a;
        if (enumC10513aCode == enumC10513a) {
            abstractC0828e.mo1479c();
        } else {
            abstractC0828e.mo1477a();
        }
    }
}
