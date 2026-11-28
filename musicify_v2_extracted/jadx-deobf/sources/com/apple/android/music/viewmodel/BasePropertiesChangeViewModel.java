package com.apple.android.music.viewmodel;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MutableLiveData;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p118F9.C1357c;
import p195J3.C2519q;
import p201J9.InterfaceC2854a;
import p735kc.C19913a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class BasePropertiesChangeViewModel extends AbstractC9159b0 implements InterfaceC15616c, InterfaceC15617d, InterfaceC15615b {
    private static boolean DEFAULT_BOOLEAN = false;
    private static double DEFAULT_DOUBLE = 0.0d;
    private static float DEFAULT_FLOAT = 0.0f;
    private static int DEFAULT_INT = 0;
    private static long DEFAULT_LONG = 0;
    private static final String TAG = "BasePropertiesChangeViewModel";
    private Map<Integer, SingleLiveEventObservable> eventObservers = new HashMap();
    private Map<Integer, MutableLiveData> liveDataAttributes = new HashMap();
    private Map<Object, List<BasePropertiesChangeViewModelObserver>> listOfObservers = new HashMap();

    /* JADX INFO: renamed from: com.apple.android.music.viewmodel.BasePropertiesChangeViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C15604a extends MutableLiveData {
        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.AbstractC9138H
        public final void setValue(Object obj) {
            if (getValue() != obj) {
                super.setValue(obj);
            } else {
                if (getValue() == 0 || getValue().equals(obj)) {
                    return;
                }
                super.setValue(obj);
            }
        }
    }

    private MutableLiveData createDistinctLiveData() {
        return new C15604a();
    }

    private void enforceOneToOneRelationshipOnObservable(int i10) {
        if (this.eventObservers.containsKey(Integer.valueOf(i10)) && this.eventObservers.get(Integer.valueOf(i10)).hasActiveObservers()) {
            throw new RuntimeException("A observable already exists for this event. We only allow a 1-1 relationship between events and observers");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:26:0x007e  */
    private void enforceProperClassType(int i10, BasePropertiesChangeViewModelObserver basePropertiesChangeViewModelObserver) {
        Type[] actualTypeArguments;
        boolean z10;
        String name;
        Type type;
        int iIndexOf;
        int iIndexOf2;
        Type[] genericInterfaces = basePropertiesChangeViewModelObserver.getClass().getGenericInterfaces();
        boolean z11 = genericInterfaces.length == 1;
        try {
            if (basePropertiesChangeViewModelObserver.getClass().getGenericSuperclass() instanceof ParameterizedType) {
                actualTypeArguments = ((ParameterizedType) basePropertiesChangeViewModelObserver.getClass().getGenericSuperclass()).getActualTypeArguments();
                if (actualTypeArguments.length == 1) {
                    z10 = true;
                }
                if (z11 && !z10) {
                    throw new RuntimeException("Observer MUST implement a class type!");
                }
                if (z11) {
                    type = genericInterfaces[0];
                    iIndexOf = type.toString().indexOf("<");
                    iIndexOf2 = type.toString().indexOf(">");
                    if (iIndexOf2 != -1 && iIndexOf == -1) {
                        throw new RuntimeException("Please template the observer on " + type.toString());
                    }
                    name = type.toString().substring(iIndexOf + 1, iIndexOf2);
                } else {
                    name = ((Class) actualTypeArguments[0]).getName();
                }
                enforceProperClassType(i10, Class.forName(name));
                return;
            }
            actualTypeArguments = null;
            enforceProperClassType(i10, Class.forName(name));
            return;
        } catch (ClassNotFoundException e10) {
            throw new RuntimeException(e10);
        }
        z10 = false;
        if (z11) {
        }
        if (z11) {
            type = genericInterfaces[0];
            iIndexOf = type.toString().indexOf("<");
            iIndexOf2 = type.toString().indexOf(">");
            if (iIndexOf2 != -1) {
            }
            name = type.toString().substring(iIndexOf + 1, iIndexOf2);
        } else {
            name = ((Class) actualTypeArguments[0]).getName();
        }
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15617d
    public void clearAllObservers(InterfaceC9131C interfaceC9131C) {
        Map<Integer, SingleLiveEventObservable> map = this.eventObservers;
        if (map == null) {
            return;
        }
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            this.eventObservers.get(it.next()).removeObservers(interfaceC9131C);
        }
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15614a
    public <T> T getAttributeValue(int i10, Class<T> cls) {
        return (T) getAttributeValue(i10, cls, null);
    }

    public Object getDefaultValue(Class cls) {
        if (cls.equals(Boolean.class)) {
            return Boolean.valueOf(DEFAULT_BOOLEAN);
        }
        if (cls.equals(Integer.class)) {
            return Integer.valueOf(DEFAULT_INT);
        }
        if (cls.equals(Long.class)) {
            return Long.valueOf(DEFAULT_LONG);
        }
        if (cls.equals(Float.class)) {
            return Float.valueOf(DEFAULT_FLOAT);
        }
        if (cls.equals(Double.class)) {
            return Double.valueOf(DEFAULT_DOUBLE);
        }
        return null;
    }

    public Object getValue(int i10) {
        if (this.liveDataAttributes.containsKey(Integer.valueOf(i10))) {
            return this.liveDataAttributes.get(Integer.valueOf(i10)).getValue();
        }
        return null;
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15616c
    public void notifyEvent(int i10) {
        notifyEvent(i10, null);
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15616c
    public void notifyStickyEvent(int i10, Object obj) {
        if (this.eventObservers.containsKey(Integer.valueOf(i10))) {
            this.eventObservers.get(Integer.valueOf(i10)).postEvent(obj);
        }
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15617d
    public void observeAttribute(int i10, BasePropertiesChangeViewModelObserver basePropertiesChangeViewModelObserver) {
        MutableLiveData mutableLiveData;
        enforceProperClassType(i10, basePropertiesChangeViewModelObserver);
        if (this.liveDataAttributes.containsKey(Integer.valueOf(i10))) {
            mutableLiveData = this.liveDataAttributes.get(Integer.valueOf(i10));
        } else {
            mutableLiveData = new MutableLiveData();
            this.liveDataAttributes.put(Integer.valueOf(i10), mutableLiveData);
        }
        mutableLiveData.observe(basePropertiesChangeViewModelObserver.getOwner(), basePropertiesChangeViewModelObserver);
    }

    public void observeDistinctAttribute(int i10, BasePropertiesChangeViewModelObserver basePropertiesChangeViewModelObserver) {
        MutableLiveData mutableLiveDataCreateDistinctLiveData;
        enforceProperClassType(i10, basePropertiesChangeViewModelObserver);
        if (this.liveDataAttributes.containsKey(Integer.valueOf(i10))) {
            mutableLiveDataCreateDistinctLiveData = this.liveDataAttributes.get(Integer.valueOf(i10));
        } else {
            mutableLiveDataCreateDistinctLiveData = createDistinctLiveData();
            this.liveDataAttributes.put(Integer.valueOf(i10), mutableLiveDataCreateDistinctLiveData);
        }
        mutableLiveDataCreateDistinctLiveData.observe(basePropertiesChangeViewModelObserver.getOwner(), basePropertiesChangeViewModelObserver);
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15617d
    public void observeEvent(int i10, BasePropertiesChangeViewModelObserver basePropertiesChangeViewModelObserver) {
        SingleLiveEventObservable singleLiveEventObservable;
        if (this.eventObservers.containsKey(Integer.valueOf(i10))) {
            singleLiveEventObservable = this.eventObservers.get(Integer.valueOf(i10));
        } else {
            singleLiveEventObservable = new SingleLiveEventObservable();
            this.eventObservers.put(Integer.valueOf(i10), singleLiveEventObservable);
        }
        singleLiveEventObservable.observe(basePropertiesChangeViewModelObserver.getOwner(), basePropertiesChangeViewModelObserver);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        this.eventObservers.clear();
        this.liveDataAttributes.clear();
        this.listOfObservers.clear();
    }

    public void postEvent(int i10) {
        postEvent(i10, null);
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15616c
    public void setAndNotifyAttributeChange(int i10, Object obj) {
        if (this.liveDataAttributes.containsKey(Integer.valueOf(i10))) {
            if (obj != null) {
                enforceProperClassType(i10, obj.getClass());
            }
            this.liveDataAttributes.get(Integer.valueOf(i10)).setValue(obj);
        } else {
            MutableLiveData mutableLiveData = new MutableLiveData();
            this.liveDataAttributes.put(Integer.valueOf(i10), mutableLiveData);
            mutableLiveData.setValue(obj);
        }
        toString();
        Objects.toString(obj);
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15616c
    public void setAndPostAttributeChange(int i10, Object obj) {
        if (this.liveDataAttributes.containsKey(Integer.valueOf(i10))) {
            if (obj != null) {
                enforceProperClassType(i10, obj.getClass());
            }
            this.liveDataAttributes.get(Integer.valueOf(i10)).postValue(obj);
        } else {
            MutableLiveData mutableLiveData = new MutableLiveData();
            this.liveDataAttributes.put(Integer.valueOf(i10), mutableLiveData);
            mutableLiveData.postValue(obj);
        }
        toString();
        Objects.toString(obj);
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15615b
    public void setAttributeValue(int i10, Object obj) {
        setAndNotifyAttributeChange(i10, obj);
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15614a
    public <T> T getAttributeValue(int i10, Class<T> cls, T t9) {
        if (this.liveDataAttributes.containsKey(Integer.valueOf(i10))) {
            enforceProperClassType(i10, cls);
            if (this.liveDataAttributes.get(Integer.valueOf(i10)).getValue() != null) {
                return this.liveDataAttributes.get(Integer.valueOf(i10)).getValue();
            }
        }
        return t9 != null ? t9 : (T) getDefaultValue(cls);
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15616c
    public void notifyEvent(int i10, Object obj) {
        if (this.eventObservers.containsKey(Integer.valueOf(i10)) && this.eventObservers.get(Integer.valueOf(i10)).hasActiveObservers()) {
            this.eventObservers.get(Integer.valueOf(i10)).postEvent(obj);
        }
    }

    @Override // com.apple.android.music.viewmodel.InterfaceC15616c
    public void postEvent(int i10, Object obj) {
        if (this.eventObservers.containsKey(Integer.valueOf(i10)) && this.eventObservers.get(Integer.valueOf(i10)).hasActiveObservers()) {
            this.eventObservers.get(Integer.valueOf(i10)).postFromBackgroundEvent(obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    private void enforceProperClassType(int i10, Class cls) {
        Class cls2;
        if (cls != null) {
            if (i10 == 6) {
                cls2 = String.class;
            } else if (i10 == 32) {
                cls2 = InterfaceC2854a.class;
            } else if (i10 == 23) {
                cls2 = Boolean.class;
            } else if (i10 != 24) {
                switch (i10) {
                    case 28:
                    case 30:
                        cls2 = Boolean.class;
                        break;
                    case 29:
                        cls2 = C19913a.class;
                        break;
                    default:
                        switch (i10) {
                            case 39:
                                cls2 = Long.class;
                                break;
                            case 40:
                                cls2 = Integer.class;
                                break;
                            case 41:
                                cls2 = String.class;
                                break;
                            default:
                                switch (i10) {
                                    case 45:
                                    case 47:
                                        cls2 = Boolean.class;
                                        break;
                                    case 46:
                                        cls2 = Integer.class;
                                        break;
                                    default:
                                        throw new RuntimeException(C2519q.m4021d(i10, "Class enforcement for ", " not defined!"));
                                }
                                break;
                        }
                        break;
                }
            } else {
                cls2 = String.class;
            }
            if (cls == cls2 || cls.isAssignableFrom(cls2) || cls2.isAssignableFrom(cls)) {
                return;
            }
            throw new RuntimeException("Class mismatch for " + i10 + " , class: " + cls + " , expected class: " + cls2);
        }
        throw new RuntimeException(C1357c.m2282a(i10, "Please add a attributes code class type for "));
    }
}
