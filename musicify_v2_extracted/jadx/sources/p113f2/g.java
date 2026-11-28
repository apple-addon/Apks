package p113f2;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<String, Constructor<? extends d>> f57522b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<Integer, ArrayList<d>> f57523a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends d>> map = new HashMap<>();
        f57522b = map;
        try {
            map.put("KeyAttribute", e.class.getConstructor(new Class[0]));
            map.put("KeyPosition", h.class.getConstructor(new Class[0]));
            map.put("KeyCycle", f.class.getConstructor(new Class[0]));
            map.put("KeyTimeCycle", j.class.getConstructor(new Class[0]));
            map.put("KeyTrigger", k.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException unused) {
        }
    }

    public g() {
    }

    public final void a(n nVar) {
        Integer numValueOf = Integer.valueOf(nVar.f57597c);
        HashMap<Integer, ArrayList<d>> map = this.f57523a;
        ArrayList<d> arrayList = map.get(numValueOf);
        if (arrayList != null) {
            nVar.w.addAll(arrayList);
        }
        ArrayList<d> arrayList2 = map.get(-1);
        if (arrayList2 != null) {
            for (d dVar : arrayList2) {
                String str = ((ConstraintLayout.b) nVar.f57596b.getLayoutParams()).f30220Y;
                String str2 = dVar.f57487c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    nVar.w.add(dVar);
                }
            }
        }
    }

    public final void b(d dVar) {
        Integer numValueOf = Integer.valueOf(dVar.f57486b);
        HashMap<Integer, ArrayList<d>> map = this.f57523a;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(dVar.f57486b), new ArrayList<>());
        }
        ArrayList<d> arrayList = map.get(Integer.valueOf(dVar.f57486b));
        if (arrayList != null) {
            arrayList.add(dVar);
        }
    }

    public g(Context context, XmlResourceParser xmlResourceParser) {
        HashMap<String, a> map;
        HashMap<String, a> map2;
        try {
            int eventType = xmlResourceParser.getEventType();
            d dVar = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlResourceParser.getName();
                    HashMap<String, Constructor<? extends d>> map3 = f57522b;
                    if (map3.containsKey(name)) {
                        try {
                            Constructor<? extends d> constructor = map3.get(name);
                            if (constructor != null) {
                                d dVarNewInstance = constructor.newInstance(new Object[0]);
                                try {
                                    dVarNewInstance.e(context, Xml.asAttributeSet(xmlResourceParser));
                                    b(dVarNewInstance);
                                } catch (Exception unused) {
                                }
                                dVar = dVarNewInstance;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (dVar != null && (map2 = dVar.f57488d) != null) {
                            a.d(context, xmlResourceParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && dVar != null && (map = dVar.f57488d) != null) {
                        a.d(context, xmlResourceParser, map);
                    }
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
