package p758m2;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Base64;
import android.util.Xml;
import com.apple.android.music.playback.C13449BR;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import p704j2.C19262a;
import p875t2.C23253f;

/* JADX INFO: renamed from: m2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20563e {

    /* JADX INFO: renamed from: m2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: m2.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a {

        /* JADX INFO: renamed from: a */
        public final c[] f66695a;

        public b(c[] cVarArr) {
            this.f66695a = cVarArr;
        }
    }

    /* JADX INFO: renamed from: m2.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f66696a;

        /* JADX INFO: renamed from: b */
        public final boolean f66697b;

        /* JADX INFO: renamed from: c */
        public final String f66698c;

        /* JADX INFO: renamed from: d */
        public final int f66699d;

        /* JADX INFO: renamed from: e */
        public final int f66700e;

        public c(int i10, int i11, int i12, String str, String str2, boolean z10) {
            this.f66696a = i10;
            this.f66697b = z10;
            this.f66698c = str2;
            this.f66699d = i11;
            this.f66700e = i12;
        }
    }

    /* JADX INFO: renamed from: m2.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements a {

        /* JADX INFO: renamed from: a */
        public final C23253f f66701a;

        /* JADX INFO: renamed from: b */
        public final C23253f f66702b;

        /* JADX INFO: renamed from: c */
        public final int f66703c;

        /* JADX INFO: renamed from: d */
        public final int f66704d;

        /* JADX INFO: renamed from: e */
        public final String f66705e;

        public d(C23253f c23253f, C23253f c23253f2, int i10, int i11, String str) {
            this.f66701a = c23253f;
            this.f66702b = c23253f2;
            this.f66704d = i10;
            this.f66703c = i11;
            this.f66705e = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m27109a(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            m27111c(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), C19262a.f61567b);
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(5);
        String string3 = typedArrayObtainAttributes.getString(6);
        String string4 = typedArrayObtainAttributes.getString(2);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int integer = typedArrayObtainAttributes.getInteger(3, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
        String string5 = typedArrayObtainAttributes.getString(7);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlResourceParser.next() != 3) {
                m27111c(xmlResourceParser);
            }
            List<List<byte[]>> listM27110b = m27110b(resources, resourceId);
            return new d(new C23253f(string, string2, listM27110b, string3), string4 != null ? new C23253f(string, string2, listM27110b, string4) : null, integer, integer2, string5);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == 2) {
                if (xmlResourceParser.getName().equals("font")) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), C19262a.f61568c);
                    int i10 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, C13449BR.sidePadding);
                    boolean z10 = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                    int i11 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                    String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                    int i12 = typedArrayObtainAttributes2.getInt(i11, 0);
                    int i13 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(i13, 0);
                    String string7 = typedArrayObtainAttributes2.getString(i13);
                    typedArrayObtainAttributes2.recycle();
                    while (xmlResourceParser.next() != 3) {
                        m27111c(xmlResourceParser);
                    }
                    arrayList.add(new c(i10, i12, resourceId2, string7, string6, z10));
                } else {
                    m27111c(xmlResourceParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new b((c[]) arrayList.toArray(new c[0]));
    }

    /* JADX INFO: renamed from: b */
    public static List<List<byte[]>> m27110b(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i10);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m27111c(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }
}
