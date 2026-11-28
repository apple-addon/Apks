package p118F9;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.C11497D0;
import java.util.Objects;
import p083Dh.InterfaceC0875g;
import p1000zh.InterfaceC25925k;
import p230Kh.C3324e;
import p394Sh.AbstractC6205a;
import p979yh.C25431a;

/* JADX INFO: renamed from: F9.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1370p implements InterfaceC0875g<Boolean, Boolean> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25925k<UpdateLibraryEvent> f4145a;

    /* JADX INFO: renamed from: b */
    public InterfaceC25925k<MediaLibrary.MediaLibraryState> f4146b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25925k f4147c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25925k f4148d;

    public C1370p(InterfaceC25925k interfaceC25925k, InterfaceC25925k interfaceC25925k2) {
        this.f4147c = interfaceC25925k;
        this.f4148d = interfaceC25925k2;
        this.f4145a = interfaceC25925k;
        this.f4146b = interfaceC25925k2;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final Boolean mo32311apply(Boolean bool) throws Throwable {
        Boolean bool2 = bool;
        if (bool2.booleanValue()) {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            InterfaceC25925k<UpdateLibraryEvent> interfaceC25925k = this.f4145a;
            boolean z10 = false;
            boolean z11 = (interfaceC25925k instanceof AbstractC6205a) && ((AbstractC6205a) interfaceC25925k).mo318e();
            InterfaceC25925k<UpdateLibraryEvent> interfaceC25925k2 = this.f4145a;
            if (interfaceC25925k2 == null || z11) {
                Objects.toString(interfaceC25925k2);
            } else {
                new C3324e(((C10503a) mediaLibraryM15114d0).f38381q.m32278i(C25431a.m31570a()), new C11497D0().m15767a()).mo32274d(this.f4145a);
                this.f4145a = null;
            }
            InterfaceC25925k<MediaLibrary.MediaLibraryState> interfaceC25925k3 = this.f4146b;
            if ((interfaceC25925k3 instanceof AbstractC6205a) && ((AbstractC6205a) interfaceC25925k3).mo318e()) {
                z10 = true;
            }
            InterfaceC25925k<MediaLibrary.MediaLibraryState> interfaceC25925k4 = this.f4146b;
            if (interfaceC25925k4 != null && !z10) {
                new C3324e(((C10503a) mediaLibraryM15114d0).f38380p.m32278i(C25431a.m31570a()), new C11497D0().m15767a()).mo32274d(this.f4146b);
                this.f4146b = null;
                return bool2;
            }
            Objects.toString(interfaceC25925k4);
        }
        return bool2;
    }
}
