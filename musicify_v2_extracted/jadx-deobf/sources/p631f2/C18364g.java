package p631f2;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import androidx.constraintlayout.widget.C8837a;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: f2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18364g {

    /* JADX INFO: renamed from: b */
    public static final HashMap<String, Constructor<? extends AbstractC18361d>> f59046b;

    /* JADX INFO: renamed from: a */
    public final HashMap<Integer, ArrayList<AbstractC18361d>> f59047a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC18361d>> map = new HashMap<>();
        f59046b = map;
        try {
            map.put("KeyAttribute", C18362e.class.getConstructor(new Class[0]));
            map.put("KeyPosition", C18365h.class.getConstructor(new Class[0]));
            map.put("KeyCycle", C18363f.class.getConstructor(new Class[0]));
            map.put("KeyTimeCycle", C18367j.class.getConstructor(new Class[0]));
            map.put("KeyTrigger", C18368k.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException unused) {
        }
    }

    public C18364g() {
    }

    /* JADX INFO: renamed from: a */
    public final void m24471a(C18371n c18371n) {
        Integer numValueOf = Integer.valueOf(c18371n.f59126c);
        HashMap<Integer, ArrayList<AbstractC18361d>> map = this.f59047a;
        ArrayList<AbstractC18361d> arrayList = map.get(numValueOf);
        if (arrayList != null) {
            c18371n.f59146w.addAll(arrayList);
        }
        ArrayList<AbstractC18361d> arrayList2 = map.get(-1);
        if (arrayList2 != null) {
            for (AbstractC18361d abstractC18361d : arrayList2) {
                String str = ((ConstraintLayout.C8835b) c18371n.f59125b.getLayoutParams()).f30663Y;
                String str2 = abstractC18361d.f59008c;
                if ((str2 == null || str == null) ? false : str.matches(str2)) {
                    c18371n.f59146w.add(abstractC18361d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24472b(AbstractC18361d abstractC18361d) {
        Integer numValueOf = Integer.valueOf(abstractC18361d.f59007b);
        HashMap<Integer, ArrayList<AbstractC18361d>> map = this.f59047a;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(abstractC18361d.f59007b), new ArrayList<>());
        }
        ArrayList<AbstractC18361d> arrayList = map.get(Integer.valueOf(abstractC18361d.f59007b));
        if (arrayList != null) {
            arrayList.add(abstractC18361d);
        }
    }

    public C18364g(Context context, XmlResourceParser xmlResourceParser) {
        HashMap<String, C8837a> map;
        HashMap<String, C8837a> map2;
        try {
            int eventType = xmlResourceParser.getEventType();
            AbstractC18361d abstractC18361d = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlResourceParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlResourceParser.getName();
                    HashMap<String, Constructor<? extends AbstractC18361d>> map3 = f59046b;
                    if (map3.containsKey(name)) {
                        try {
                            Constructor<? extends AbstractC18361d> constructor = map3.get(name);
                            if (constructor != null) {
                                AbstractC18361d abstractC18361dNewInstance = constructor.newInstance(new Object[0]);
                                try {
                                    abstractC18361dNewInstance.mo24468e(context, Xml.asAttributeSet(xmlResourceParser));
                                    m24472b(abstractC18361dNewInstance);
                                } catch (Exception unused) {
                                }
                                abstractC18361d = abstractC18361dNewInstance;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception unused2) {
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (abstractC18361d != null && (map2 = abstractC18361d.f59009d) != null) {
                            C8837a.m11546d(context, xmlResourceParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && abstractC18361d != null && (map = abstractC18361d.f59009d) != null) {
                        C8837a.m11546d(context, xmlResourceParser, map);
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
