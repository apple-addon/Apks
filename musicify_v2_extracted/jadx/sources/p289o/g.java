package p289o;

import H.C1151a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import com.apple.android.music.playback.queue.LookupType;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;
import p310p.c;
import p330q.F;
import p330q.X;
import p468x2.AbstractC6758b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f66263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f66264f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f66265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f66266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f66267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f66268d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class<?>[] f66269c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f66270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f66271b;

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f66271b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f66270a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public CharSequence f66272A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public CharSequence f66273B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Menu f66277a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f66284h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f66285i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f66286j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f66287k;
        public CharSequence l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f66288m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f66289n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f66290o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f66291p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f66292q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f66293r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f66294s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f66295t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f66296u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f66297v;
        public int w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f66298x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f66299y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public AbstractC6758b f66300z;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public ColorStateList f66274C = null;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public PorterDuff.Mode f66275D = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66278b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f66279c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f66280d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f66281e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f66282f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f66283g = true;

        public b(Menu menu) {
            this.f66277a = menu;
        }

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f66267c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception unused) {
                return null;
            }
        }

        public final void b(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f66294s).setVisible(this.f66295t).setEnabled(this.f66296u).setCheckable(this.f66293r >= 1).setTitleCondensed(this.l).setIcon(this.f66288m);
            int i10 = this.f66297v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            String str = this.f66299y;
            g gVar = g.this;
            if (str != null) {
                if (gVar.f66267c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                if (gVar.f66268d == null) {
                    gVar.f66268d = g.a(gVar.f66267c);
                }
                Object obj = gVar.f66268d;
                String str2 = this.f66299y;
                a aVar = new a();
                aVar.f66270a = obj;
                Class<?> cls = obj.getClass();
                try {
                    aVar.f66271b = cls.getMethod(str2, a.f66269c);
                    menuItem.setOnMenuItemClickListener(aVar);
                } catch (Exception e10) {
                    StringBuilder sbH = C1151a.h("Couldn't resolve menu item onClick handler ", str2, " in class ");
                    sbH.append(cls.getName());
                    InflateException inflateException = new InflateException(sbH.toString());
                    inflateException.initCause(e10);
                    throw inflateException;
                }
            }
            if (this.f66293r >= 2) {
                if (menuItem instanceof h) {
                    ((h) menuItem).d(true);
                } else if (menuItem instanceof c) {
                    c cVar = (c) menuItem;
                    try {
                        Method method = cVar.f67477e;
                        p313p2.b bVar = cVar.f67476d;
                        if (method == null) {
                            cVar.f67477e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f67477e.invoke(bVar, Boolean.TRUE);
                    } catch (Exception unused) {
                    }
                }
            }
            String str3 = this.f66298x;
            if (str3 != null) {
                menuItem.setActionView((View) a(str3, g.f66263e, gVar.f66265a));
                z10 = true;
            }
            int i11 = this.w;
            if (i11 > 0 && !z10) {
                menuItem.setActionView(i11);
            }
            AbstractC6758b abstractC6758b = this.f66300z;
            if (abstractC6758b != null && (menuItem instanceof p313p2.b)) {
                ((p313p2.b) menuItem).h(abstractC6758b);
            }
            CharSequence charSequence = this.f66272A;
            boolean z11 = menuItem instanceof p313p2.b;
            if (z11) {
                ((p313p2.b) menuItem).setContentDescription(charSequence);
            } else {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.f66273B;
            if (z11) {
                ((p313p2.b) menuItem).setTooltipText(charSequence2);
            } else {
                menuItem.setTooltipText(charSequence2);
            }
            char c10 = this.f66289n;
            int i12 = this.f66290o;
            if (z11) {
                ((p313p2.b) menuItem).setAlphabeticShortcut(c10, i12);
            } else {
                menuItem.setAlphabeticShortcut(c10, i12);
            }
            char c11 = this.f66291p;
            int i13 = this.f66292q;
            if (z11) {
                ((p313p2.b) menuItem).setNumericShortcut(c11, i13);
            } else {
                menuItem.setNumericShortcut(c11, i13);
            }
            PorterDuff.Mode mode = this.f66275D;
            if (mode != null) {
                if (z11) {
                    ((p313p2.b) menuItem).setIconTintMode(mode);
                } else {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.f66274C;
            if (colorStateList != null) {
                if (z11) {
                    ((p313p2.b) menuItem).setIconTintList(colorStateList);
                } else {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f66263e = clsArr;
        f66264f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f66267c = context;
        Object[] objArr = {context};
        this.f66265a = objArr;
        this.f66266b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [o.g] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r10;
        int i10;
        ?? r11;
        ColorStateList colorStateList;
        b bVar = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            r10 = 1;
            i10 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == r10) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType == i10) {
                if (!z11) {
                    String name2 = xmlResourceParser.getName();
                    boolean zEquals = name2.equals("group");
                    g gVar = g.this;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = gVar.f66267c.obtainStyledAttributes(attributeSet, p191j.a.f59959q);
                        bVar.f66278b = ObtainStyledAttributes.getResourceId(r10, 0);
                        bVar.f66279c = ObtainStyledAttributes.getInt(3, 0);
                        bVar.f66280d = ObtainStyledAttributes.getInt(4, 0);
                        bVar.f66281e = ObtainStyledAttributes.getInt(5, 0);
                        bVar.f66282f = ObtainStyledAttributes.getBoolean(2, r10);
                        bVar.f66283g = ObtainStyledAttributes.getBoolean(0, r10);
                        ObtainStyledAttributes.recycle();
                    } else if (name2.equals(LookupType.ITEM)) {
                        X xE = X.e(gVar.f66267c, attributeSet, p191j.a.f59960r);
                        TypedArray typedArray = xE.f68786b;
                        bVar.f66285i = typedArray.getResourceId(2, 0);
                        bVar.f66286j = (typedArray.getInt(5, bVar.f66279c) & (-65536)) | (typedArray.getInt(6, bVar.f66280d) & 65535);
                        bVar.f66287k = typedArray.getText(7);
                        bVar.l = typedArray.getText(8);
                        bVar.f66288m = typedArray.getResourceId(0, 0);
                        String string = typedArray.getString(9);
                        bVar.f66289n = string == null ? (char) 0 : string.charAt(0);
                        bVar.f66290o = typedArray.getInt(16, 4096);
                        String string2 = typedArray.getString(10);
                        bVar.f66291p = string2 == null ? (char) 0 : string2.charAt(0);
                        bVar.f66292q = typedArray.getInt(20, 4096);
                        if (typedArray.hasValue(11)) {
                            bVar.f66293r = typedArray.getBoolean(11, false) ? 1 : 0;
                        } else {
                            bVar.f66293r = bVar.f66281e;
                        }
                        bVar.f66294s = typedArray.getBoolean(3, false);
                        bVar.f66295t = typedArray.getBoolean(4, bVar.f66282f);
                        bVar.f66296u = typedArray.getBoolean(1, bVar.f66283g);
                        bVar.f66297v = typedArray.getInt(21, -1);
                        bVar.f66299y = typedArray.getString(12);
                        bVar.w = typedArray.getResourceId(13, 0);
                        bVar.f66298x = typedArray.getString(15);
                        String string3 = typedArray.getString(14);
                        if (string3 != null && bVar.w == 0 && bVar.f66298x == null) {
                            bVar.f66300z = (AbstractC6758b) bVar.a(string3, f66264f, gVar.f66266b);
                        } else {
                            bVar.f66300z = null;
                        }
                        bVar.f66272A = typedArray.getText(17);
                        bVar.f66273B = typedArray.getText(22);
                        if (typedArray.hasValue(19)) {
                            bVar.f66275D = F.c(typedArray.getInt(19, -1), bVar.f66275D);
                            colorStateList = null;
                        } else {
                            colorStateList = null;
                            bVar.f66275D = null;
                        }
                        if (typedArray.hasValue(18)) {
                            bVar.f66274C = xE.a(18);
                        } else {
                            bVar.f66274C = colorStateList;
                        }
                        xE.g();
                        bVar.f66284h = false;
                        xmlResourceParser = xmlResourceParser;
                        r11 = 1;
                    } else if (name2.equals("menu")) {
                        r11 = 1;
                        bVar.f66284h = true;
                        SubMenu subMenuAddSubMenu = bVar.f66277a.addSubMenu(bVar.f66278b, bVar.f66285i, bVar.f66286j, bVar.f66287k);
                        bVar.b(subMenuAddSubMenu.getItem());
                        xmlResourceParser = xmlResourceParser;
                        b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlResourceParser = xmlResourceParser;
                        r11 = 1;
                        str = name2;
                        z11 = true;
                    }
                }
                r11 = r10;
                z10 = z10;
            } else if (eventType != 3) {
                r11 = r10;
                z10 = z10;
            } else {
                String name3 = xmlResourceParser.getName();
                if (z11 && name3.equals(str)) {
                    xmlResourceParser = xmlResourceParser;
                    r11 = r10;
                    z11 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        bVar.f66278b = 0;
                        bVar.f66279c = 0;
                        bVar.f66280d = 0;
                        bVar.f66281e = 0;
                        bVar.f66282f = r10;
                        bVar.f66283g = r10;
                    } else if (name3.equals(LookupType.ITEM)) {
                        if (!bVar.f66284h) {
                            AbstractC6758b abstractC6758b = bVar.f66300z;
                            if (abstractC6758b == null || !abstractC6758b.hasSubMenu()) {
                                bVar.f66284h = r10;
                                bVar.b(bVar.f66277a.add(bVar.f66278b, bVar.f66285i, bVar.f66286j, bVar.f66287k));
                            } else {
                                bVar.f66284h = r10;
                                bVar.b(bVar.f66277a.addSubMenu(bVar.f66278b, bVar.f66285i, bVar.f66286j, bVar.f66287k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        ?? r12 = r10;
                        z10 = r12 == true ? 1 : 0;
                        r11 = r12;
                    }
                    r11 = r10;
                    z10 = z10;
                }
            }
            eventType = xmlResourceParser.next();
            r10 = r11;
            i10 = 2;
            z10 = z10;
            z11 = z11;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i10, Menu menu) {
        if (!(menu instanceof p313p2.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f66267c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof f) {
                    f fVar = (f) menu;
                    if (!fVar.f29443p) {
                        fVar.y();
                        z10 = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((f) menu).x();
                }
                layout.close();
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z10) {
                ((f) menu).x();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
