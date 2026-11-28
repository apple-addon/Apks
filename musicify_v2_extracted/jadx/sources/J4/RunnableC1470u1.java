package J4;

import android.text.Layout;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.common.views.CustomTextView;
import p338q8.AbstractC6074q4;

/* JADX INFO: renamed from: J4.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1470u1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9032a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9034c;

    public /* synthetic */ RunnableC1470u1(C1391e1 c1391e1, BinderC1495z1.a aVar) {
        this.f9033b = c1391e1;
        this.f9034c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Layout layout;
        int lineCount;
        int ellipsisStart;
        Object obj = this.f9034c;
        Object obj2 = this.f9033b;
        switch (this.f9032a) {
            case 0:
                C1391e1 c1391e1 = (C1391e1) obj2;
                if (!c1391e1.f8511p) {
                    ((BinderC1495z1.a) obj).f(c1391e1);
                    break;
                }
                break;
            default:
                String str = DialogHostFragment.f38410d;
                CustomTextView prompt = ((AbstractC6074q4) obj2).f73251e0;
                kotlin.jvm.internal.l.f(prompt, "prompt");
                if (prompt.getLayout() != null && (lineCount = (layout = prompt.getLayout()).getLineCount()) != 0 && (ellipsisStart = layout.getEllipsisStart(lineCount - 1)) > 0) {
                    String str2 = (String) obj;
                    if (Gj.w.x(str2, "\"", false)) {
                        String strSubstring = str2.substring(0, Math.max(0, ellipsisStart - 2));
                        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                        String strConcat = strSubstring.concat("…\"");
                        if (!kotlin.jvm.internal.l.c(strConcat, prompt.getText().toString())) {
                            prompt.setText(strConcat);
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ RunnableC1470u1(DialogHostFragment dialogHostFragment, AbstractC6074q4 abstractC6074q4, String str) {
        this.f9033b = abstractC6074q4;
        this.f9034c = str;
    }
}
