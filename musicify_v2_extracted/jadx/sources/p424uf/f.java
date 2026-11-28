package p424uf;

import J3.B;
import J3.G;
import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends androidx.appcompat.view.menu.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f76923A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Class<?> f76924z;

    public f(Context context, Class<?> cls, int i10) {
        super(context);
        this.f76924z = cls;
        this.f76923A = i10;
    }

    @Override // androidx.appcompat.view.menu.f
    public final h a(int i10, int i11, int i12, CharSequence charSequence) {
        int size = this.f29434f.size() + 1;
        int i13 = this.f76923A;
        if (size > i13) {
            String simpleName = this.f76924z.getSimpleName();
            throw new IllegalArgumentException(B.a(G.c("Maximum number of items supported by ", i13, simpleName, " is ", ". Limit can be checked with "), simpleName, "#getMaxItemCount()"));
        }
        y();
        h hVarA = super.a(i10, i11, i12, charSequence);
        hVarA.d(true);
        x();
        return hVarA;
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f76924z.getSimpleName().concat(" does not support submenus"));
    }
}
