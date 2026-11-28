package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import p041Bj.C0433a;
import p809p2.InterfaceMenuItemC21507b;
import p943x2.AbstractC24880b;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8608h implements InterfaceMenuItemC21507b {

    /* JADX INFO: renamed from: A */
    public AbstractC24880b f29879A;

    /* JADX INFO: renamed from: B */
    public MenuItem.OnActionExpandListener f29880B;

    /* JADX INFO: renamed from: a */
    public final int f29882a;

    /* JADX INFO: renamed from: b */
    public final int f29883b;

    /* JADX INFO: renamed from: c */
    public final int f29884c;

    /* JADX INFO: renamed from: d */
    public final int f29885d;

    /* JADX INFO: renamed from: e */
    public CharSequence f29886e;

    /* JADX INFO: renamed from: f */
    public CharSequence f29887f;

    /* JADX INFO: renamed from: g */
    public Intent f29888g;

    /* JADX INFO: renamed from: h */
    public char f29889h;

    /* JADX INFO: renamed from: j */
    public char f29891j;

    /* JADX INFO: renamed from: l */
    public Drawable f29893l;

    /* JADX INFO: renamed from: n */
    public final C8606f f29895n;

    /* JADX INFO: renamed from: o */
    public SubMenuC8613m f29896o;

    /* JADX INFO: renamed from: p */
    public MenuItem.OnMenuItemClickListener f29897p;

    /* JADX INFO: renamed from: q */
    public CharSequence f29898q;

    /* JADX INFO: renamed from: r */
    public CharSequence f29899r;

    /* JADX INFO: renamed from: y */
    public int f29906y;

    /* JADX INFO: renamed from: z */
    public View f29907z;

    /* JADX INFO: renamed from: i */
    public int f29890i = 4096;

    /* JADX INFO: renamed from: k */
    public int f29892k = 4096;

    /* JADX INFO: renamed from: m */
    public int f29894m = 0;

    /* JADX INFO: renamed from: s */
    public ColorStateList f29900s = null;

    /* JADX INFO: renamed from: t */
    public PorterDuff.Mode f29901t = null;

    /* JADX INFO: renamed from: u */
    public boolean f29902u = false;

    /* JADX INFO: renamed from: v */
    public boolean f29903v = false;

    /* JADX INFO: renamed from: w */
    public boolean f29904w = false;

    /* JADX INFO: renamed from: x */
    public int f29905x = 16;

    /* JADX INFO: renamed from: C */
    public boolean f29881C = false;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements AbstractC24880b.b {
        public a() {
        }
    }

    public C8608h(C8606f c8606f, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f29895n = c8606f;
        this.f29882a = i11;
        this.f29883b = i10;
        this.f29884c = i12;
        this.f29885d = i13;
        this.f29886e = charSequence;
        this.f29906y = i14;
    }

    /* JADX INFO: renamed from: a */
    public static void m11262a(int i10, int i11, String str, StringBuilder sb2) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m11263b(Drawable drawable) {
        if (drawable != null && this.f29904w && (this.f29902u || this.f29903v)) {
            drawable = drawable.mutate();
            if (this.f29902u) {
                drawable.setTintList(this.f29900s);
            }
            if (this.f29903v) {
                drawable.setTintMode(this.f29901t);
            }
            this.f29904w = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11264c() {
        AbstractC24880b abstractC24880b;
        if ((this.f29906y & 8) != 0) {
            if (this.f29907z == null && (abstractC24880b = this.f29879A) != null) {
                this.f29907z = abstractC24880b.onCreateActionView(this);
            }
            if (this.f29907z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f29906y & 8) == 0) {
            return false;
        }
        if (this.f29907z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f29880B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f29895n.mo11236d(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m11265d(boolean z10) {
        this.f29905x = (z10 ? 4 : 0) | (this.f29905x & (-5));
    }

    /* JADX INFO: renamed from: e */
    public final void m11266e(boolean z10) {
        if (z10) {
            this.f29905x |= 32;
        } else {
            this.f29905x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!m11264c()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f29880B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f29895n.mo11238f(this);
        }
        return false;
    }

    @Override // p809p2.InterfaceMenuItemC21507b
    /* JADX INFO: renamed from: f */
    public final AbstractC24880b mo11267f() {
        return this.f29879A;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f29907z;
        if (view != null) {
            return view;
        }
        AbstractC24880b abstractC24880b = this.f29879A;
        if (abstractC24880b == null) {
            return null;
        }
        View viewOnCreateActionView = abstractC24880b.onCreateActionView(this);
        this.f29907z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f29892k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f29891j;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f29898q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f29883b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f29893l;
        if (drawable != null) {
            return m11263b(drawable);
        }
        int i10 = this.f29894m;
        if (i10 == 0) {
            return null;
        }
        Drawable drawableM810f = C0433a.m810f(this.f29895n.f29852a, i10);
        this.f29894m = 0;
        this.f29893l = drawableM810f;
        return m11263b(drawableM810f);
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f29900s;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f29901t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f29888g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f29882a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f29890i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f29889h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f29884c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f29896o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.f29886e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f29887f;
        return charSequence != null ? charSequence : this.f29886e;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f29899r;
    }

    @Override // p809p2.InterfaceMenuItemC21507b
    /* JADX INFO: renamed from: h */
    public final InterfaceMenuItemC21507b mo11268h(AbstractC24880b abstractC24880b) {
        AbstractC24880b abstractC24880b2 = this.f29879A;
        if (abstractC24880b2 != null) {
            abstractC24880b2.reset();
        }
        this.f29907z = null;
        this.f29879A = abstractC24880b;
        this.f29895n.mo11248p(true);
        AbstractC24880b abstractC24880b3 = this.f29879A;
        if (abstractC24880b3 != null) {
            abstractC24880b3.setVisibilityListener(new a());
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f29896o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f29881C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f29905x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f29905x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f29905x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        AbstractC24880b abstractC24880b = this.f29879A;
        if (abstractC24880b == null || !abstractC24880b.overridesItemVisibility()) {
            return (this.f29905x & 8) == 0;
        }
        return (this.f29905x & 8) == 0 && this.f29879A.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i10;
        this.f29907z = view;
        this.f29879A = null;
        if (view != null && view.getId() == -1 && (i10 = this.f29882a) > 0) {
            view.setId(i10);
        }
        C8606f c8606f = this.f29895n;
        c8606f.f29862k = true;
        c8606f.mo11248p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        if (this.f29891j == c10) {
            return this;
        }
        this.f29891j = Character.toLowerCase(c10);
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        int i10 = this.f29905x;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f29905x = i11;
        if (i10 != i11) {
            this.f29895n.mo11248p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        int i10 = this.f29905x;
        if ((i10 & 4) == 0) {
            int i11 = (i10 & (-3)) | (z10 ? 2 : 0);
            this.f29905x = i11;
            if (i10 != i11) {
                this.f29895n.mo11248p(false);
            }
            return this;
        }
        C8606f c8606f = this.f29895n;
        c8606f.getClass();
        ArrayList<C8608h> arrayList = c8606f.f29857f;
        int size = arrayList.size();
        c8606f.m11257y();
        for (int i12 = 0; i12 < size; i12++) {
            C8608h c8608h = arrayList.get(i12);
            if (c8608h.f29883b == this.f29883b && (c8608h.f29905x & 4) != 0 && c8608h.isCheckable()) {
                boolean z11 = c8608h == this;
                int i13 = c8608h.f29905x;
                int i14 = (z11 ? 2 : 0) | (i13 & (-3));
                c8608h.f29905x = i14;
                if (i13 != i14) {
                    c8608h.f29895n.mo11248p(false);
                }
            }
        }
        c8606f.m11256x();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f29905x |= 16;
        } else {
            this.f29905x &= -17;
        }
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f29894m = 0;
        this.f29893l = drawable;
        this.f29904w = true;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f29900s = colorStateList;
        this.f29902u = true;
        this.f29904w = true;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f29901t = mode;
        this.f29903v = true;
        this.f29904w = true;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f29888g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        if (this.f29889h == c10) {
            return this;
        }
        this.f29889h = c10;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f29880B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f29897p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f29889h = c10;
        this.f29891j = Character.toLowerCase(c11);
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f29906y = i10;
        C8606f c8606f = this.f29895n;
        c8606f.f29862k = true;
        c8606f.mo11248p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f29886e = charSequence;
        this.f29895n.mo11248p(false);
        SubMenuC8613m subMenuC8613m = this.f29896o;
        if (subMenuC8613m != null) {
            subMenuC8613m.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f29887f = charSequence;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        int i10 = this.f29905x;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f29905x = i11;
        if (i10 != i11) {
            C8606f c8606f = this.f29895n;
            c8606f.f29859h = true;
            c8606f.mo11248p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f29886e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final InterfaceMenuItemC21507b setContentDescription(CharSequence charSequence) {
        this.f29898q = charSequence;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final InterfaceMenuItemC21507b setTooltipText(CharSequence charSequence) {
        this.f29899r = charSequence;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f29891j == c10 && this.f29892k == i10) {
            return this;
        }
        this.f29891j = Character.toLowerCase(c10);
        this.f29892k = KeyEvent.normalizeMetaState(i10);
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f29889h == c10 && this.f29890i == i10) {
            return this;
        }
        this.f29889h = c10;
        this.f29890i = KeyEvent.normalizeMetaState(i10);
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // p809p2.InterfaceMenuItemC21507b, android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f29889h = c10;
        this.f29890i = KeyEvent.normalizeMetaState(i10);
        this.f29891j = Character.toLowerCase(c11);
        this.f29892k = KeyEvent.normalizeMetaState(i11);
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f29893l = null;
        this.f29894m = i10;
        this.f29904w = true;
        this.f29895n.mo11248p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.f29895n.f29852a.getString(i10));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        int i11;
        Context context = this.f29895n.f29852a;
        View viewInflate = LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false);
        this.f29907z = viewInflate;
        this.f29879A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i11 = this.f29882a) > 0) {
            viewInflate.setId(i11);
        }
        C8606f c8606f = this.f29895n;
        c8606f.f29862k = true;
        c8606f.mo11248p(true);
        return this;
    }
}
