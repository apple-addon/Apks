package p196J4;

import android.text.Layout;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.common.views.CustomTextView;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p829q8.AbstractC22598q4;

/* JADX INFO: renamed from: J4.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2790u1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9141a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9142b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9143c;

    public /* synthetic */ RunnableC2790u1(C2694e1 c2694e1, BinderC2820z1.a aVar) {
        this.f9142b = c2694e1;
        this.f9143c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Layout layout;
        int lineCount;
        int ellipsisStart;
        Object obj = this.f9143c;
        Object obj2 = this.f9142b;
        switch (this.f9141a) {
            case 0:
                C2694e1 c2694e1 = (C2694e1) obj2;
                if (!c2694e1.f8607p) {
                    ((BinderC2820z1.a) obj).mo3987f(c2694e1);
                    break;
                }
                break;
            default:
                String str = DialogHostFragment.f39579d;
                CustomTextView prompt = ((AbstractC22598q4) obj2).f74959e0;
                C19981l.m26524f(prompt, "prompt");
                if (prompt.getLayout() != null && (lineCount = (layout = prompt.getLayout()).getLineCount()) != 0 && (ellipsisStart = layout.getEllipsisStart(lineCount - 1)) > 0) {
                    String str2 = (String) obj;
                    if (C1732w.m2979x(str2, "\"", false)) {
                        String strSubstring = str2.substring(0, Math.max(0, ellipsisStart - 2));
                        C19981l.m26524f(strSubstring, "substring(...)");
                        String strConcat = strSubstring.concat("…\"");
                        if (!C19981l.m26521c(strConcat, prompt.getText().toString())) {
                            prompt.setText(strConcat);
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC2790u1(DialogHostFragment dialogHostFragment, AbstractC22598q4 abstractC22598q4, String str) {
        this.f9142b = abstractC22598q4;
        this.f9143c = str;
    }
}
