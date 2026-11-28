package p900uf;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import p195J3.C2446B;
import p195J3.C2456G;

/* JADX INFO: renamed from: uf.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23520f extends C8606f {

    /* JADX INFO: renamed from: A */
    public final int f78678A;

    /* JADX INFO: renamed from: z */
    public final Class<?> f78679z;

    public C23520f(Context context, Class<?> cls, int i10) {
        super(context);
        this.f78679z = cls;
        this.f78678A = i10;
    }

    @Override // androidx.appcompat.view.menu.C8606f
    /* JADX INFO: renamed from: a */
    public final C8608h mo11233a(int i10, int i11, int i12, CharSequence charSequence) {
        int size = this.f29857f.size() + 1;
        int i13 = this.f78678A;
        if (size > i13) {
            String simpleName = this.f78679z.getSimpleName();
            throw new IllegalArgumentException(C2446B.m3847a(C2456G.m3869c("Maximum number of items supported by ", i13, simpleName, " is ", ". Limit can be checked with "), simpleName, "#getMaxItemCount()"));
        }
        m11257y();
        C8608h c8608hMo11233a = super.mo11233a(i10, i11, i12, charSequence);
        c8608hMo11233a.m11265d(true);
        m11256x();
        return c8608hMo11233a;
    }

    @Override // androidx.appcompat.view.menu.C8606f, android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f78679z.getSimpleName().concat(" does not support submenus"));
    }
}
