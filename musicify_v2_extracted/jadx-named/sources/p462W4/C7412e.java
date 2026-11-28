package p462W4;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import androidx.preference.C9371c;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.SwitchPreference;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: W4.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7412e {

    /* JADX INFO: renamed from: e */
    public static final Class<?>[] f25082e = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: f */
    public static final HashMap<String, Constructor<?>> f25083f = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public final Context f25084a;

    /* JADX INFO: renamed from: c */
    public final C7413f f25086c;

    /* JADX INFO: renamed from: b */
    public final Object[] f25085b = new Object[2];

    /* JADX INFO: renamed from: d */
    public final String[] f25087d = {Preference.class.getPackage().getName() + ".", SwitchPreference.class.getPackage().getName() + "."};

    public C7412e(Context context, C7413f c7413f) {
        this.f25084a = context;
        this.f25086c = c7413f;
    }

    /* JADX INFO: renamed from: a */
    public final Preference m9849a(String str, String[] strArr, AttributeSet attributeSet) throws InflateException, ClassNotFoundException {
        Class<?> cls;
        HashMap<String, Constructor<?>> map = f25083f;
        Constructor<?> constructor = map.get(str);
        if (constructor == null) {
            try {
                try {
                    ClassLoader classLoader = this.f25084a.getClassLoader();
                    if (strArr == null || strArr.length == 0) {
                        cls = Class.forName(str, false, classLoader);
                    } else {
                        cls = null;
                        ClassNotFoundException e10 = null;
                        for (String str2 : strArr) {
                            try {
                                cls = Class.forName(str2 + str, false, classLoader);
                                break;
                            } catch (ClassNotFoundException e11) {
                                e10 = e11;
                            }
                        }
                        if (cls == null) {
                            if (e10 != null) {
                                throw e10;
                            }
                            throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                        }
                    }
                    constructor = cls.getConstructor(f25082e);
                    constructor.setAccessible(true);
                    map.put(str, constructor);
                } catch (ClassNotFoundException e12) {
                    throw e12;
                }
            } catch (Exception e13) {
                InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                inflateException.initCause(e13);
                throw inflateException;
            }
        }
        Object[] objArr = this.f25085b;
        objArr[1] = attributeSet;
        return (Preference) constructor.newInstance(objArr);
    }

    /* JADX INFO: renamed from: b */
    public final Preference m9850b(String str, AttributeSet attributeSet) {
        try {
            return -1 == str.indexOf(46) ? m9849a(str, this.f25087d, attributeSet) : m9849a(str, null, attributeSet);
        } catch (InflateException e10) {
            throw e10;
        } catch (ClassNotFoundException e11) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class (not found)" + str);
            inflateException.initCause(e11);
            throw inflateException;
        } catch (Exception e12) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e12);
            throw inflateException2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final PreferenceGroup m9851c(XmlResourceParser xmlResourceParser, PreferenceGroup preferenceGroup) {
        int next;
        synchronized (this.f25085b) {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
            this.f25085b[0] = this.f25084a;
            do {
                try {
                    try {
                        try {
                            next = xmlResourceParser.next();
                            if (next == 2) {
                                break;
                            }
                        } catch (IOException e10) {
                            InflateException inflateException = new InflateException(xmlResourceParser.getPositionDescription() + ": " + e10.getMessage());
                            inflateException.initCause(e10);
                            throw inflateException;
                        }
                    } catch (InflateException e11) {
                        throw e11;
                    }
                } catch (XmlPullParserException e12) {
                    InflateException inflateException2 = new InflateException(e12.getMessage());
                    inflateException2.initCause(e12);
                    throw inflateException2;
                }
            } while (next != 1);
            if (next != 2) {
                throw new InflateException(xmlResourceParser.getPositionDescription() + ": No start tag found!");
            }
            PreferenceGroup preferenceGroup2 = (PreferenceGroup) m9850b(xmlResourceParser.getName(), attributeSetAsAttributeSet);
            if (preferenceGroup == null) {
                preferenceGroup2.m13248u(this.f25086c);
                preferenceGroup = preferenceGroup2;
            }
            m9852d(xmlResourceParser, preferenceGroup, attributeSetAsAttributeSet);
        }
        return preferenceGroup;
    }

    /* JADX INFO: renamed from: d */
    public final void m9852d(XmlResourceParser xmlResourceParser, Preference preference, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        long jLongValue;
        int depth = xmlResourceParser.getDepth();
        while (true) {
            int next = xmlResourceParser.next();
            if ((next == 3 && xmlResourceParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                String name = xmlResourceParser.getName();
                if ("intent".equals(name)) {
                    try {
                        preference.f33448y = Intent.parseIntent(this.f25084a.getResources(), xmlResourceParser, attributeSet);
                    } catch (IOException e10) {
                        XmlPullParserException xmlPullParserException = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException.initCause(e10);
                        throw xmlPullParserException;
                    }
                } else if ("extra".equals(name)) {
                    Resources resources = this.f25084a.getResources();
                    if (preference.f33411L == null) {
                        preference.f33411L = new Bundle();
                    }
                    resources.parseBundleExtra("extra", attributeSet, preference.f33411L);
                    try {
                        int depth2 = xmlResourceParser.getDepth();
                        while (true) {
                            int next2 = xmlResourceParser.next();
                            if (next2 == 1 || (next2 == 3 && xmlResourceParser.getDepth() <= depth2)) {
                                break;
                            }
                        }
                    } catch (IOException e11) {
                        XmlPullParserException xmlPullParserException2 = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException2.initCause(e11);
                        throw xmlPullParserException2;
                    }
                } else {
                    Preference preferenceM9850b = m9850b(name, attributeSet);
                    PreferenceGroup preferenceGroup = (PreferenceGroup) preference;
                    if (!preferenceGroup.f33452q0.contains(preferenceM9850b)) {
                        if (preferenceM9850b.f33447x != null) {
                            PreferenceGroup preferenceGroup2 = preferenceGroup;
                            while (true) {
                                PreferenceGroup preferenceGroup3 = preferenceGroup2.f33441k0;
                                if (preferenceGroup3 == null) {
                                    break;
                                } else {
                                    preferenceGroup2 = preferenceGroup3;
                                }
                            }
                            preferenceGroup2.m13252H(preferenceM9850b.f33447x);
                        }
                        int i10 = preferenceM9850b.f33433g;
                        if (i10 == Integer.MAX_VALUE) {
                            if (preferenceGroup.f33453r0) {
                                int i11 = preferenceGroup.f33454s0;
                                preferenceGroup.f33454s0 = i11 + 1;
                                if (i11 != i10) {
                                    preferenceM9850b.f33433g = i11;
                                    C9371c c9371c = preferenceM9850b.f33437i0;
                                    if (c9371c != null) {
                                        Handler handler = c9371c.f33516h;
                                        C9371c.a aVar = c9371c.f33517i;
                                        handler.removeCallbacks(aVar);
                                        handler.post(aVar);
                                    }
                                }
                            }
                            if (preferenceM9850b instanceof PreferenceGroup) {
                                ((PreferenceGroup) preferenceM9850b).f33453r0 = preferenceGroup.f33453r0;
                            }
                        }
                        int iBinarySearch = Collections.binarySearch(preferenceGroup.f33452q0, preferenceM9850b);
                        if (iBinarySearch < 0) {
                            iBinarySearch = (iBinarySearch * (-1)) - 1;
                        }
                        boolean zMo13229F = preferenceGroup.mo13229F();
                        if (preferenceM9850b.f33418X == zMo13229F) {
                            preferenceM9850b.f33418X = !zMo13229F;
                            preferenceM9850b.mo13246s(preferenceM9850b.mo13229F());
                            preferenceM9850b.mo13226r();
                        }
                        synchronized (preferenceGroup) {
                            preferenceGroup.f33452q0.add(iBinarySearch, preferenceM9850b);
                        }
                        C7413f c7413f = preferenceGroup.f33423b;
                        String str = preferenceM9850b.f33447x;
                        if (str == null || !preferenceGroup.f33451p0.containsKey(str)) {
                            synchronized (c7413f) {
                                jLongValue = c7413f.f25089b;
                                c7413f.f25089b = 1 + jLongValue;
                            }
                        } else {
                            jLongValue = preferenceGroup.f33451p0.get(str).longValue();
                            preferenceGroup.f33451p0.remove(str);
                        }
                        preferenceM9850b.f33425c = jLongValue;
                        preferenceM9850b.f33427d = true;
                        try {
                            preferenceM9850b.m13248u(c7413f);
                            preferenceM9850b.f33427d = false;
                            if (preferenceM9850b.f33441k0 != null) {
                                throw new IllegalStateException("This preference already has a parent. You must remove the existing parent before assigning a new one.");
                            }
                            preferenceM9850b.f33441k0 = preferenceGroup;
                            if (preferenceGroup.f33455t0) {
                                preferenceM9850b.mo13247t();
                            }
                            C9371c c9371c2 = preferenceGroup.f33437i0;
                            if (c9371c2 != null) {
                                Handler handler2 = c9371c2.f33516h;
                                C9371c.a aVar2 = c9371c2.f33517i;
                                handler2.removeCallbacks(aVar2);
                                handler2.post(aVar2);
                            }
                        } catch (Throwable th2) {
                            preferenceM9850b.f33427d = false;
                            throw th2;
                        }
                    }
                    m9852d(xmlResourceParser, preferenceM9850b, attributeSet);
                }
            }
        }
    }
}
