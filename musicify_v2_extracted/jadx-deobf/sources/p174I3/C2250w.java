package p174I3;

import androidx.media3.exoplayer.C9200c;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.utils.C15597y;
import kotlin.jvm.internal.C19981l;
import p047C3.C0522f;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p452Ve.InterfaceC7196f;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: I3.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2250w implements C0522f.a, InterfaceC0875g, InterfaceC0873e, InterfaceC7196f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7248a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f7249b;

    public /* synthetic */ C2250w(Object obj, int i10) {
        this.f7248a = i10;
        this.f7249b = obj;
    }

    @Override // p047C3.C0522f.a
    /* JADX INFO: renamed from: a */
    public void mo1015a(Object obj, Object obj2) {
        ((Integer) obj).getClass();
        Integer num = (Integer) obj2;
        final int iIntValue = num.intValue();
        C9200c c9200c = (C9200c) this.f7249b;
        c9200c.m12864M0();
        c9200c.m12856E0(1, 10, num);
        c9200c.m12856E0(2, 10, num);
        c9200c.f32202m.m1055f(21, new C0549w.a() { // from class: I3.E
            @Override // p047C3.C0549w.a
            public final void invoke(Object obj3) {
                ((InterfaceC25705F.c) obj3).onAudioSessionIdChanged(iIntValue);
            }
        });
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object svQueryResults) {
        String str = NewPlayerQueueViewFragment.f47753J0;
        C19981l.m26525g(svQueryResults, "svQueryResults");
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f7249b;
        newPlayerQueueViewFragment.f47766n0 = true;
        if (newPlayerQueueViewFragment.f47767o0 != null) {
            newPlayerQueueViewFragment.f47767o0 = Boolean.valueOf(newPlayerQueueViewFragment.f47765m0);
        }
        newPlayerQueueViewFragment.m17339d2((AbstractC10525l) svQueryResults);
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        switch (this.f7248a) {
            case 1:
                EnumC11551N.b bVar = (EnumC11551N.b) obj;
                EnumC11551N enumC11551N = (EnumC11551N) this.f7249b;
                enumC11551N.getClass();
                enumC11551N.m15829v(bVar.f41752a, bVar);
                return bVar;
            default:
                return ((LibraryPrimaryViewModel) this.f7249b).lambda$onStart$9((Boolean) obj);
        }
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        WebViewModel.C11241b.b bVar = ((C15597y) this.f7249b).f52848c;
        if (bVar != null) {
            bVar.m15628a(null);
        }
    }
}
