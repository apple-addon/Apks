package p775n6;

import ai.C8537n;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import p041Bj.C0433a;
import p118F9.C1357c;
import p688i6.C19098c;
import p688i6.C19102g;
import p708j6.C19316b;
import p708j6.EnumC19317c;
import p708j6.InterfaceC19322h;
import p708j6.InterfaceC19325k;
import p729k6.InterfaceC19681a;
import p729k6.InterfaceC19682b;

/* JADX INFO: renamed from: n6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20757f {

    /* JADX INFO: renamed from: a */
    public static final C19098c f67395a = new C19098c(0);

    /* JADX INFO: renamed from: n6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f67396a;

        static {
            int[] iArr = new int[EnumC19317c.values().length];
            try {
                iArr[EnumC19317c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC19317c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC19317c.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f67396a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m27347a(C19102g c19102g) {
        int i10 = a.f67396a[c19102g.f61158f.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new C8537n();
            }
            InterfaceC19322h interfaceC19322h = c19102g.f61151D.f61138a;
            InterfaceC19322h interfaceC19322h2 = c19102g.f61175w;
            if (interfaceC19322h != null || !(interfaceC19322h2 instanceof C19316b)) {
                InterfaceC19681a interfaceC19681a = c19102g.f61155c;
                if (!(interfaceC19681a instanceof InterfaceC19682b) || !(interfaceC19322h2 instanceof InterfaceC19325k)) {
                    return false;
                }
                InterfaceC19682b interfaceC19682b = (InterfaceC19682b) interfaceC19681a;
                if (!(interfaceC19682b.getView() instanceof ImageView) || interfaceC19682b.getView() != ((InterfaceC19325k) interfaceC19322h2).getView()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final Drawable m27348b(C19102g c19102g, ColorDrawable colorDrawable, Integer num) {
        if (colorDrawable == null) {
            colorDrawable = null;
            if (num != null) {
                if (num.intValue() == 0) {
                    return null;
                }
                Context context = c19102g.f61153a;
                int iIntValue = num.intValue();
                Drawable drawableM810f = C0433a.m810f(context, iIntValue);
                if (drawableM810f != null) {
                    return drawableM810f;
                }
                throw new IllegalStateException(C1357c.m2282a(iIntValue, "Invalid resource ID: ").toString());
            }
        }
        return colorDrawable;
    }
}
