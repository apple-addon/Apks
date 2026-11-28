package p196J4;

import android.view.ActionMode;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C13653e;
import kotlin.jvm.internal.C19981l;
import p648g0.ActionModeCallbackC18610p;
import p648g0.C18596b;
import p648g0.InterfaceC18616v;
import p987z3.C25746y;

/* JADX INFO: renamed from: J4.g4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2709g4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8686a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8687b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8688c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f8689d;

    public /* synthetic */ RunnableC2709g4(Object obj, Object obj2, Object obj3, int i10) {
        this.f8686a = i10;
        this.f8687b = obj;
        this.f8688c = obj2;
        this.f8689d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8686a) {
            case 0:
                C2572G2 c2572g2 = (C2572G2) this.f8687b;
                if (!c2572g2.m4226p()) {
                    ((BinderC2721i4.d) this.f8688c).mo4027a(c2572g2.f8187t, (C2767q2.f) this.f8689d);
                }
                break;
            case 1:
                C13653e.a aVar = C13653e.f47634e;
                if (!((String) this.f8687b).equals(aVar != null ? aVar.f47641a : null)) {
                    C13653e.a aVar2 = C13653e.f47634e;
                    BaseContentItem baseContentItem = (BaseContentItem) this.f8689d;
                    if (aVar2 == null) {
                        baseContentItem.getTitle();
                    } else {
                        baseContentItem.getTitle();
                    }
                } else {
                    C13653e.f47630a.m17287D((C25746y) this.f8688c);
                }
                break;
            default:
                C18596b c18596b = (C18596b) this.f8687b;
                ActionMode actionModeStartActionMode = c18596b.f59943a.startActionMode(new ActionModeCallbackC18610p((InterfaceC18616v) this.f8688c), 1);
                C19981l.m26521c(c18596b.f59950h, actionModeStartActionMode);
                if (actionModeStartActionMode == null) {
                    ((C18596b.b) this.f8689d).close();
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RunnableC2709g4(String str, C25746y c25746y, PlaybackItem playbackItem) {
        this.f8686a = 1;
        this.f8687b = str;
        this.f8688c = c25746y;
        this.f8689d = (BaseContentItem) playbackItem;
    }
}
