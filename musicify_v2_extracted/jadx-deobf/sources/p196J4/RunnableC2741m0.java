package p196J4;

import com.apple.android.music.player.fragment.NewPlayerQueueViewFragment;
import kotlin.jvm.internal.C19981l;
import p360R3.C4962F;
import p620ea.C18261a;
import p957xg.C25134o;

/* JADX INFO: renamed from: J4.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2741m0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8845a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8846b;

    public /* synthetic */ RunnableC2741m0(Object obj, int i10) {
        this.f8845a = i10;
        this.f8846b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        String reference;
        switch (this.f8845a) {
            case 0:
                ((C2544B) this.f8846b).release();
                return;
            case 1:
                ((C4962F) this.f8846b).f16745n0 = true;
                return;
            case 2:
                NewPlayerQueueViewFragment newPlayerQueueViewFragment = (NewPlayerQueueViewFragment) this.f8846b;
                NewPlayerQueueViewFragment.C136983 c136983 = newPlayerQueueViewFragment.f47775w0;
                if (c136983 != null) {
                    C18261a c18261a = newPlayerQueueViewFragment.f47772t0;
                    if (c18261a == null) {
                        C19981l.m26531m("adapter");
                        throw null;
                    }
                    c136983.mo13384H0(c18261a.f58713n + 1);
                }
                NewPlayerQueueViewFragment.C136983 c136984 = newPlayerQueueViewFragment.f47775w0;
                if (c136984 != null) {
                    C18261a c18261a2 = newPlayerQueueViewFragment.f47772t0;
                    if (c18261a2 == null) {
                        C19981l.m26531m("adapter");
                        throw null;
                    }
                    c136984.mo13417u1(c18261a2.f58713n + 1, 0);
                }
                Boolean bool = newPlayerQueueViewFragment.f47767o0;
                if (bool == null || !bool.booleanValue()) {
                    return;
                }
                newPlayerQueueViewFragment.f47767o0 = null;
                return;
            default:
                C25134o c25134o = (C25134o) this.f8846b;
                synchronized (c25134o.f85761g) {
                    try {
                        z10 = false;
                        if (c25134o.f85761g.isMarked()) {
                            reference = c25134o.f85761g.getReference();
                            c25134o.f85761g.set(reference, false);
                            z10 = true;
                        } else {
                            reference = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z10) {
                    c25134o.f85755a.m31265h(c25134o.f85757c, reference);
                    return;
                }
                return;
        }
    }
}
