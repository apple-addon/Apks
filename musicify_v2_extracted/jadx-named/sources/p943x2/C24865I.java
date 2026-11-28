package p943x2;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: x2.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24865I extends AbstractC19983n implements InterfaceC21233l<View, Iterator<? extends View>> {

    /* JADX INFO: renamed from: a */
    public static final C24865I f84643a = new C24865I(1);

    @Override // p803oi.InterfaceC21233l
    public final Iterator<? extends View> invoke(View view) {
        View view2 = view;
        ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
        if (viewGroup != null) {
            return new C24866J(viewGroup);
        }
        return null;
    }
}
