package J4;

import android.view.ActionMode;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.player.C3890e;
import p132g0.C4984b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8591d;

    public /* synthetic */ g4(Object obj, Object obj2, Object obj3, int i10) {
        this.f8588a = i10;
        this.f8589b = obj;
        this.f8590c = obj2;
        this.f8591d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8588a) {
            case 0:
                G2 g10 = (G2) this.f8589b;
                if (!g10.p()) {
                    ((i4.d) this.f8590c).a(g10.f8095t, (C1452q2.f) this.f8591d);
                }
                break;
            case 1:
                C3890e.a aVar = C3890e.f46363e;
                if (!((String) this.f8589b).equals(aVar != null ? aVar.f46370a : null)) {
                    C3890e.a aVar2 = C3890e.f46363e;
                    BaseContentItem baseContentItem = (BaseContentItem) this.f8591d;
                    if (aVar2 == null) {
                        baseContentItem.getTitle();
                    } else {
                        baseContentItem.getTitle();
                    }
                } else {
                    C3890e.f46359a.D((p509z3.y) this.f8590c);
                }
                break;
            default:
                C4984b c4984b = (C4984b) this.f8589b;
                ActionMode actionModeStartActionMode = c4984b.f58392a.startActionMode(new p132g0.p((p132g0.v) this.f8590c), 1);
                kotlin.jvm.internal.l.c(c4984b.f58399h, actionModeStartActionMode);
                if (actionModeStartActionMode == null) {
                    ((C4984b.C0689b) this.f8591d).close();
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g4(String str, p509z3.y yVar, PlaybackItem playbackItem) {
        this.f8588a = 1;
        this.f8589b = str;
        this.f8590c = yVar;
        this.f8591d = (BaseContentItem) playbackItem;
    }
}
