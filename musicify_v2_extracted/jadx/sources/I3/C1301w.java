package I3;

import C3.C0988f;
import C3.C1004w;
import Ve.InterfaceC2603f;
import com.apple.android.music.commerce.WebViewModel;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import com.apple.android.music.utils.C4184y;

/* JADX INFO: renamed from: I3.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1301w implements C0988f.a, Dh.g, Dh.e, InterfaceC2603f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7175b;

    public /* synthetic */ C1301w(Object obj, int i10) {
        this.f7174a = i10;
        this.f7175b = obj;
    }

    @Override // C3.C0988f.a
    public void a(Object obj, Object obj2) {
        ((Integer) obj).getClass();
        Integer num = (Integer) obj2;
        final int iIntValue = num.intValue();
        androidx.media3.exoplayer.c cVar = (androidx.media3.exoplayer.c) this.f7175b;
        cVar.M0();
        cVar.E0(1, 10, num);
        cVar.E0(2, 10, num);
        cVar.f31732m.f(21, new C1004w.a() { // from class: I3.E
            @Override // C3.C1004w.a
            public final void invoke(Object obj3) {
                ((z3.F.c) obj3).onAudioSessionIdChanged(iIntValue);
            }
        });
    }

    @Override // Dh.e
    public void accept(Object svQueryResults) {
        String str = NewPlayerQueueViewFragment.f46482J0;
        kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
        NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f7175b;
        newPlayerQueueViewFragment.f46495n0 = true;
        if (newPlayerQueueViewFragment.f46496o0 != null) {
            newPlayerQueueViewFragment.f46496o0 = Boolean.valueOf(newPlayerQueueViewFragment.f46494m0);
        }
        newPlayerQueueViewFragment.d2((com.apple.android.medialibrary.results.l) svQueryResults);
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        switch (this.f7174a) {
            case 1:
                com.apple.android.music.common.N.b bVar = (com.apple.android.music.common.N.b) obj;
                com.apple.android.music.common.N n10 = (com.apple.android.music.common.N) this.f7175b;
                n10.getClass();
                n10.v(bVar.f40566a, bVar);
                return bVar;
            default:
                return ((LibraryPrimaryViewModel) this.f7175b).lambda$onStart$9((Boolean) obj);
        }
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        WebViewModel.b.C0474b c0474b = ((C4184y) this.f7175b).f51465c;
        if (c0474b != null) {
            c0474b.a(null);
        }
    }
}
