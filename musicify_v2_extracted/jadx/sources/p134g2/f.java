package p134g2;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f58532b = new SparseArray<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<b> f58534b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f58535c;

        public a(Context context, XmlResourceParser xmlResourceParser) {
            this.f58535c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58524t);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f58533a = typedArrayObtainStyledAttributes.getResourceId(index, this.f58533a);
                } else if (index == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f58535c);
                    this.f58535c = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    TtmlNode.TAG_LAYOUT.equals(resourceTypeName);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f58536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f58537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f58538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f58539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f58540e;

        public b(Context context, XmlResourceParser xmlResourceParser) {
            this.f58536a = Float.NaN;
            this.f58537b = Float.NaN;
            this.f58538c = Float.NaN;
            this.f58539d = Float.NaN;
            this.f58540e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58527x);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f58540e);
                    this.f58540e = resourceId;
                    String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                    context.getResources().getResourceName(resourceId);
                    TtmlNode.TAG_LAYOUT.equals(resourceTypeName);
                } else if (index == 1) {
                    this.f58539d = typedArrayObtainStyledAttributes.getDimension(index, this.f58539d);
                } else if (index == 2) {
                    this.f58537b = typedArrayObtainStyledAttributes.getDimension(index, this.f58537b);
                } else if (index == 3) {
                    this.f58538c = typedArrayObtainStyledAttributes.getDimension(index, this.f58538c);
                } else if (index == 4) {
                    this.f58536a = typedArrayObtainStyledAttributes.getDimension(index, this.f58536a);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public final boolean a(float f10, float f11) {
            float f12 = this.f58536a;
            if (!Float.isNaN(f12) && f10 < f12) {
                return false;
            }
            float f13 = this.f58537b;
            if (!Float.isNaN(f13) && f11 < f13) {
                return false;
            }
            float f14 = this.f58538c;
            if (!Float.isNaN(f14) && f10 > f14) {
                return false;
            }
            float f15 = this.f58539d;
            return Float.isNaN(f15) || f11 <= f15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public f(Context context, XmlResourceParser xmlResourceParser) {
        this.f58531a = -1;
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), d.f58525u);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == 0) {
                this.f58531a = typedArrayObtainStyledAttributes.getResourceId(index, this.f58531a);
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
                        this.f58532b.put(aVar.f58533a, aVar);
                    } else if (b10 == 3) {
                        b bVar = new b(context, xmlResourceParser);
                        if (aVar != null) {
                            aVar.f58534b.add(bVar);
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

    public final int a(int i10) {
        float f10 = -1;
        SparseArray<a> sparseArray = this.f58532b;
        int i11 = 0;
        if (-1 == i10) {
            a aVarValueAt = i10 == -1 ? sparseArray.valueAt(0) : sparseArray.get(-1);
            if (aVarValueAt != null) {
                while (true) {
                    ArrayList<b> arrayList = aVarValueAt.f58534b;
                    if (i11 >= arrayList.size()) {
                        i11 = -1;
                        break;
                    }
                    if (arrayList.get(i11).a(f10, f10)) {
                        break;
                    }
                    i11++;
                }
                if (-1 != i11) {
                    return i11 == -1 ? aVarValueAt.f58535c : aVarValueAt.f58534b.get(i11).f58540e;
                }
            }
        } else {
            a aVar = sparseArray.get(i10);
            if (aVar != null) {
                while (true) {
                    ArrayList<b> arrayList2 = aVar.f58534b;
                    if (i11 >= arrayList2.size()) {
                        i11 = -1;
                        break;
                    }
                    if (arrayList2.get(i11).a(f10, f10)) {
                        break;
                    }
                    i11++;
                }
                return i11 == -1 ? aVar.f58535c : aVar.f58534b.get(i11).f58540e;
            }
        }
        return -1;
    }
}
