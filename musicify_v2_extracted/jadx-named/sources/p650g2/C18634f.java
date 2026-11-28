package p650g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: g2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18634f {

    /* JADX INFO: renamed from: a */
    public final int f60086a;

    /* JADX INFO: renamed from: b */
    public final SparseArray<a> f60087b = new SparseArray<>();

    /* JADX INFO: renamed from: g2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f60088a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<b> f60089b = new ArrayList<>();

        /* JADX INFO: renamed from: c */
        public final int f60090c;

        public a(Context context, XmlResourceParser xmlResourceParser) {
            this.f60090c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60078t);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f60088a = typedArrayObtainStyledAttributes.getResourceId(index, this.f60088a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f60090c);
                    this.f60090c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    TtmlNode.TAG_LAYOUT.equals(resourceTypeName);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: g2.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final float f60091a;

        /* JADX INFO: renamed from: b */
        public final float f60092b;

        /* JADX INFO: renamed from: c */
        public final float f60093c;

        /* JADX INFO: renamed from: d */
        public final float f60094d;

        /* JADX INFO: renamed from: e */
        public final int f60095e;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f60091a = Float.NaN;
            this.f60092b = Float.NaN;
            this.f60093c = Float.NaN;
            this.f60094d = Float.NaN;
            this.f60095e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60082x);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f60095e);
                    this.f60095e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    TtmlNode.TAG_LAYOUT.equals(resourceTypeName);
                } else if (index == 1) {
                    this.f60094d = typedArrayObtainStyledAttributes.getDimension(index, this.f60094d);
                } else if (index == 2) {
                    this.f60092b = typedArrayObtainStyledAttributes.getDimension(index, this.f60092b);
                } else if (index == 3) {
                    this.f60093c = typedArrayObtainStyledAttributes.getDimension(index, this.f60093c);
                } else if (index == 4) {
                    this.f60091a = typedArrayObtainStyledAttributes.getDimension(index, this.f60091a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m24766a(float f10, float f11) {
            float f12 = this.f60091a;
            if (!Float.isNaN(f12) && f10 < f12) {
                return false;
            }
            float f13 = this.f60092b;
            if (!Float.isNaN(f13) && f11 < f13) {
                return false;
            }
            float f14 = this.f60093c;
            if (!Float.isNaN(f14) && f10 > f14) {
                return false;
            }
            float f15 = this.f60094d;
            return Float.isNaN(f15) || f11 <= f15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C18634f(Context context, XmlResourceParser xmlResourceParser) {
        this.f60086a = -1;
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), C18632d.f60079u);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f60086a = typedArrayObtainStyledAttributes.getResourceId(index, this.f60086a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            a aVar = null;
            while (true) {
                byte b10 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals("StateSet")) {
                                b10 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    if (b10 == 2) {
                        aVar = new a(context, xmlResourceParser);
                        this.f60087b.put(aVar.f60088a, aVar);
                    } else if (b10 == 3) {
                        b bVar = new b(context, xmlResourceParser);
                        if (aVar != null) {
                            aVar.f60089b.add(bVar);
                        }
                    }
                } else if (eventType == 3 && "StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m24765a(int i10) {
        float f10 = -1;
        SparseArray<a> sparseArray = this.f60087b;
        int i11 = 0;
        if (-1 == i10) {
            a aVarValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(-1);
            if (aVarValueAt != null) {
                while (true) {
                    ArrayList<b> arrayList = aVarValueAt.f60089b;
                    if (i11 >= arrayList.size()) {
                        i11 = -1;
                        break;
                    }
                    if (arrayList.get(i11).m24766a(f10, f10)) {
                        break;
                    }
                    i11++;
                }
                if (-1 != i11) {
                    return i11 == -1 ? aVarValueAt.f60090c : aVarValueAt.f60089b.get(i11).f60095e;
                }
            }
        } else {
            a aVar = sparseArray.get(i10);
            if (aVar != null) {
                while (true) {
                    ArrayList<b> arrayList2 = aVar.f60089b;
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                        break;
                    }
                    if (arrayList2.get(i11).m24766a(f10, f10)) {
                        break;
                    }
                    i11++;
                }
                return i11 == -1 ? aVar.f60090c : aVar.f60089b.get(i11).f60095e;
            }
        }
        return -1;
    }
}
