package p609e;

import android.content.res.Resources;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: e.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18186D extends AbstractC19983n implements InterfaceC21233l<Resources, Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C18186D f58493a = new C18186D(1);

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(Resources resources) {
        Resources resources2 = resources;
        C19981l.m26525g(resources2, "resources");
        return Boolean.valueOf((resources2.getConfiguration().uiMode & 48) == 32);
    }
}
