package p253m2;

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
import p272n2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f65057a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<b, SparseArray<a>> f65058b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f65059c = new Object();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f65060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f65061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f65062c;

        public a(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f65060a = colorStateList;
            this.f65061b = configuration;
            this.f65062c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f65063a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Resources.Theme f65064b;

        public b(Resources resources, Resources.Theme theme) {
            this.f65063a = resources;
            this.f65064b = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f65063a.equals(bVar.f65063a) && Objects.equals(this.f65064b, bVar.f65064b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.f65063a, this.f65064b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
        public final void a(int i10) {
            new Handler(Looper.getMainLooper()).post(new p077d9.a(i10, 1, this));
        }

        public abstract void b(int i10);

        public abstract void c(Typeface typeface);
    }

    public static Typeface a(Context context, int i10) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i10, new TypedValue(), 0, null, false, false);
    }

    public static Typeface b(Context context, int i10, TypedValue typedValue, int i11, c cVar, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceB = null;
        if (string.startsWith("res/")) {
            Typeface typefaceC = e.f65678b.c(e.d(resources, i10, string, typedValue.assetCookie, i11));
            if (typefaceC != null) {
                if (cVar != null) {
                    new Handler(Looper.getMainLooper()).post(new h(cVar, typefaceC));
                }
                typefaceB = typefaceC;
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        e.a aVarA = e.a(resources.getXml(i10), resources);
                        if (aVarA != null) {
                            typefaceB = e.b(context, aVarA, resources, i10, string, typedValue.assetCookie, i11, cVar, z10);
                        } else if (cVar != null) {
                            cVar.a(-3);
                        }
                    } else {
                        Typeface typefaceC2 = e.c(resources, i10, string, typedValue.assetCookie, i11);
                        if (cVar != null) {
                            if (typefaceC2 != null) {
                                new Handler(Looper.getMainLooper()).post(new h(cVar, typefaceC2));
                            } else {
                                cVar.a(-3);
                            }
                        }
                        typefaceB = typefaceC2;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (cVar != null) {
                        cVar.a(-3);
                    }
                }
            }
        } else if (cVar != null) {
            cVar.a(-3);
        }
        if (typefaceB != null || cVar != null || z11) {
            return typefaceB;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }
}
