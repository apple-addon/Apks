package p177I6;

import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import p017Ah.InterfaceC0136b;
import p047C3.RunnableC0520e;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1572k;
import p342Q6.C4741c;
import p494Xh.C7847c;
import p843r2.C22903d;
import p910v5.AbstractC23659p;

/* JADX INFO: renamed from: I6.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2281O implements InterfaceC1572k, C22903d.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f7330a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7331b;

    public /* synthetic */ C2281O(Object obj, Object obj2) {
        this.f7330a = obj;
        this.f7331b = obj2;
    }

    @Override // p136G6.InterfaceC1572k
    /* JADX INFO: renamed from: b */
    public void mo1781b(UpdateLibraryEvent updateLibraryEvent) {
        InterfaceC0136b interfaceC0136b;
        C2283Q c2283q = (C2283Q) this.f7330a;
        C7847c c7847c = c2283q.f7336i;
        if (c7847c.m10291q()) {
            c7847c.mo1744c(updateLibraryEvent);
        }
        if (updateLibraryEvent.m15051a()) {
            SVMediaError sVMediaError = updateLibraryEvent.f38355b;
            Objects.toString(sVMediaError.code());
            C4741c.a.m7030a(c2283q.f7333f);
            if (!c2283q.mo1452o() || (interfaceC0136b = c2283q.f7347d) == null || interfaceC0136b.mo318e()) {
                return;
            }
            ((InterfaceC25929o) this.f7331b).onSuccess(sVMediaError);
        }
    }

    @Override // p843r2.C22903d.a
    public void onCancel() {
        ((AbstractC23659p) this.f7330a).cancel();
        ((RunnableC0520e) this.f7331b).run();
    }
}
