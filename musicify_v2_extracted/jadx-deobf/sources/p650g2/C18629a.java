package p650g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C8839c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: g2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18629a {

    /* JADX INFO: renamed from: a */
    public final ConstraintLayout f60044a;

    /* JADX INFO: renamed from: b */
    public int f60045b = -1;

    /* JADX INFO: renamed from: c */
    public int f60046c = -1;

    /* JADX INFO: renamed from: d */
    public final SparseArray<a> f60047d = new SparseArray<>();

    /* JADX INFO: renamed from: e */
    public final SparseArray<C8839c> f60048e = new SparseArray<>();

    /* JADX INFO: renamed from: g2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f60049a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<b> f60050b = new ArrayList<>();

        /* JADX INFO: renamed from: c */
        public final int f60051c;

        /* JADX INFO: renamed from: d */
        public final C8839c f60052d;

        public a(Context context, XmlResourceParser xmlResourceParser) {
            this.f60051c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60078t);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f60049a = typedArrayObtainStyledAttributes.getResourceId(index, this.f60049a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f60051c);
                    this.f60051c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        C8839c c8839c = new C8839c();
                        this.f60052d = c8839c;
                        c8839c.m11570e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: g2.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final float f60053a;

        /* JADX INFO: renamed from: b */
        public final float f60054b;

        /* JADX INFO: renamed from: c */
        public final float f60055c;

        /* JADX INFO: renamed from: d */
        public final float f60056d;

        /* JADX INFO: renamed from: e */
        public final int f60057e;

        /* JADX INFO: renamed from: f */
        public final C8839c f60058f;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f60053a = Float.NaN;
            this.f60054b = Float.NaN;
            this.f60055c = Float.NaN;
            this.f60056d = Float.NaN;
            this.f60057e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60082x);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f60057e);
                    this.f60057e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    if (TtmlNode.TAG_LAYOUT.equals(resourceTypeName)) {
                        C8839c c8839c = new C8839c();
                        this.f60058f = c8839c;
                        c8839c.m11570e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f60056d = typedArrayObtainStyledAttributes.getDimension(index, this.f60056d);
                } else if (index == 2) {
                    this.f60054b = typedArrayObtainStyledAttributes.getDimension(index, this.f60054b);
                } else if (index == 3) {
                    this.f60055c = typedArrayObtainStyledAttributes.getDimension(index, this.f60055c);
                } else if (index == 4) {
                    this.f60053a = typedArrayObtainStyledAttributes.getDimension(index, this.f60053a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m24764a(float f10, float f11) {
            float f12 = this.f60053a;
            if (!Float.isNaN(f12) && f10 < f12) {
                return false;
            }
            float f13 = this.f60054b;
            if (!Float.isNaN(f13) && f11 < f13) {
                return false;
            }
            float f14 = this.f60055c;
            if (!Float.isNaN(f14) && f10 > f14) {
                return false;
            }
            float f15 = this.f60056d;
            return Float.isNaN(f15) || f11 <= f15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C18629a(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f60044a = constraintLayout;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b10 = -1;
                            } else {
                                b10 = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b10 = -1;
                            } else {
                                b10 = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b10 = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b10 = -1;
                            } else {
                                b10 = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b10 = -1;
                            } else {
                                b10 = 3;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 2) {
                        aVar = new a(context, xml);
                        this.f60047d.put(aVar.f60049a, aVar);
                    } else if (b10 == 3) {
                        b bVar = new b(context, xml);
                        if (aVar != null) {
                            aVar.f60050b.add(bVar);
                        }
                    } else if (b10 == 4) {
                        m24763a(context, xml);
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24763a(Context context, XmlResourceParser xmlResourceParser) {
        C8839c c8839c = new C8839c();
        int attributeCount = xmlResourceParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlResourceParser.getAttributeName(i10);
            String attributeValue = xmlResourceParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1 && attributeValue.length() > 1) {
                    identifier = Integer.parseInt(attributeValue.substring(1));
                }
                c8839c.m11575l(context, xmlResourceParser);
                this.f60048e.put(identifier, c8839c);
                return;
            }
        }
    }
}
