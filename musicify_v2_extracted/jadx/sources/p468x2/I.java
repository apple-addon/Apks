package p468x2;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I extends n implements l<View, Iterator<? extends View>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I f82795a = new I(1);

    @Override // p308oi.l
    public final Iterator<? extends View> invoke(View view) {
        View view2 = view;
        ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
        if (viewGroup != null) {
            return new J(viewGroup);
        }
        return null;
    }
}
