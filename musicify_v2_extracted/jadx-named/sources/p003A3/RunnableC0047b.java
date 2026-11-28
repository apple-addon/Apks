package p003A3;

import androidx.media3.exoplayer.C9200c;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.material.timepicker.C17696a;
import p196J4.C2672a3;
import p352Qg.C4795f;
import p481X3.C7638e;
import p609e.ActivityC18198i;

/* JADX INFO: renamed from: A3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0047b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f125b;

    public /* synthetic */ RunnableC0047b(Object obj, int i10) {
        this.f124a = i10;
        this.f125b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f125b;
        switch (this.f124a) {
            case 0:
                C0048c.a aVar = (C0048c.a) obj;
                if (C0048c.this.f129d) {
                    C9200c.this.m12861J0(false, 3);
                }
                break;
            case 1:
                ((C2672a3) obj).m4266M();
                break;
            case 2:
                ((C4795f) obj).m7073a();
                break;
            case 3:
                C7638e.this.f25932h.mo10134d();
                break;
            case 4:
                int i10 = RecentlySearchedFragment.f50420m0;
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C13332c.m16938i((RecentlySearchedFragment) obj, null);
                break;
            case 5:
                ((AudioRendererEventListener.EventDispatcher) obj).lambda$filledFirstDecodedBuffer$7();
                break;
            case 6:
                ((C17696a) obj).mo22584q();
                break;
            default:
                int i11 = ActivityC18198i.f58510V;
                ((ActivityC18198i) obj).invalidateOptionsMenu();
                break;
        }
    }
}
