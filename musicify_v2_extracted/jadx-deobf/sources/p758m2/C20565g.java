package p758m2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p600d9.RunnableC18066a;
import p771n2.C20731e;

/* JADX INFO: renamed from: m2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20565g {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<TypedValue> f66708a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap<b, SparseArray<a>> f66709b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c */
    public static final Object f66710c = new Object();

    /* JADX INFO: renamed from: m2.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final ColorStateList f66711a;

        /* JADX INFO: renamed from: b */
        public final Configuration f66712b;

        /* JADX INFO: renamed from: c */
        public final int f66713c;

        public a(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f66711a = colorStateList;
            this.f66712b = configuration;
            this.f66713c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: renamed from: m2.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Resources f66714a;

        /* JADX INFO: renamed from: b */
        public final Resources.Theme f66715b;

        public b(Resources resources, Resources.Theme theme) {
            this.f66714a = resources;
            this.f66715b = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f66714a.equals(bVar.f66714a) && Objects.equals(this.f66715b, bVar.f66715b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.f66714a, this.f66715b);
        }
    }

    /* JADX INFO: renamed from: m2.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public final void m27114a(int i10) {
            new Handler(Looper.getMainLooper()).post(new RunnableC18066a(i10, 1, this));
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo27115b(int i10);

        /* JADX INFO: renamed from: c */
        public abstract void mo27116c(Typeface typeface);
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m27112a(Context context, int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return m27113b(context, i10, new TypedValue(), 0, null, false, false);
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m27113b(Context context, int i10, TypedValue typedValue, int i11, c cVar, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceM27303b = null;
        if (string.startsWith("res/")) {
            Typeface typefaceM2135c = C20731e.f67334b.m2135c(C20731e.m27305d(resources, i10, string, typedValue.assetCookie, i11));
            if (typefaceM2135c != null) {
                if (cVar != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC20566h(cVar, typefaceM2135c));
                }
                typefaceM27303b = typefaceM2135c;
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        C20563e.a aVarM27109a = C20563e.m27109a(resources.getXml(i10), resources);
                        if (aVarM27109a != null) {
                            typefaceM27303b = C20731e.m27303b(context, aVarM27109a, resources, i10, string, typedValue.assetCookie, i11, cVar, z10);
                        } else if (cVar != null) {
                            cVar.m27114a(-3);
                        }
                    } else {
                        Typeface typefaceM27304c = C20731e.m27304c(resources, i10, string, typedValue.assetCookie, i11);
                        if (cVar != null) {
                            if (typefaceM27304c != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC20566h(cVar, typefaceM27304c));
                            } else {
                                cVar.m27114a(-3);
                            }
                        }
                        typefaceM27303b = typefaceM27304c;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (cVar != null) {
                        cVar.m27114a(-3);
                    }
                }
            }
        } else if (cVar != null) {
            cVar.m27114a(-3);
        }
        if (typefaceM27303b != null || cVar != null || z11) {
            return typefaceM27303b;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }
}
