package androidx.lifecycle;

import bi.C10086y;
import ci.C10360c;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p355Qj.InterfaceC4871j0;
import p844r3.C22910b;
import p844r3.C22911c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandle {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f31960a;

    /* JADX INFO: renamed from: b */
    public final C22910b f31961b;

    public SavedStateHandle(C10360c c10360c) {
        this.f31960a = new LinkedHashMap();
        this.f31961b = new C22910b(c10360c);
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m12790a(String key) {
        T t9;
        C19981l.m26525g(key, "key");
        C22910b c22910b = this.f31961b;
        LinkedHashMap linkedHashMap = c22910b.f76391a;
        LinkedHashMap linkedHashMap2 = c22910b.f76394d;
        try {
            InterfaceC4871j0 interfaceC4871j0 = (InterfaceC4871j0) linkedHashMap2.get(key);
            if (interfaceC4871j0 != null && (t9 = (T) interfaceC4871j0.getValue()) != null) {
                return t9;
            }
            return (T) linkedHashMap.get(key);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(key);
            c22910b.f76393c.remove(key);
            linkedHashMap2.remove(key);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final SavingStateLiveData m12791b(String str, boolean z10, Object obj) {
        SavingStateLiveData savingStateLiveData;
        C22910b c22910b = this.f31961b;
        if (c22910b.f76394d.containsKey(str)) {
            throw new IllegalArgumentException(C1364j.m2297c("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", str, "', but not both.").toString());
        }
        LinkedHashMap linkedHashMap = this.f31960a;
        Object obj2 = linkedHashMap.get(str);
        if (obj2 == null) {
            LinkedHashMap linkedHashMap2 = c22910b.f76391a;
            if (linkedHashMap2.containsKey(str)) {
                savingStateLiveData = new SavingStateLiveData(this, str, linkedHashMap2.get(str));
            } else if (z10) {
                linkedHashMap2.put(str, obj);
                savingStateLiveData = new SavingStateLiveData(this, str, obj);
            } else {
                savingStateLiveData = new SavingStateLiveData(this, str);
            }
            obj2 = savingStateLiveData;
            linkedHashMap.put(str, obj2);
        }
        return (SavingStateLiveData) obj2;
    }

    /* JADX INFO: renamed from: c */
    public final void m12792c(String key, Comparable comparable) {
        C19981l.m26525g(key, "key");
        if (comparable != null) {
            List<Class<? extends Object>> list = C22911c.f76396a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!((Class) it.next()).isInstance(comparable));
            }
            throw new IllegalArgumentException(("Can't put value with type " + comparable.getClass() + " into saved state").toString());
        }
        List<Class<? extends Object>> list2 = C22911c.f76396a;
        Object obj = this.f31960a.get(key);
        MutableLiveData mutableLiveData = obj instanceof MutableLiveData ? (MutableLiveData) obj : null;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(comparable);
        }
        this.f31961b.m29235a(key, comparable);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m26487d2 = {"Landroidx/lifecycle/SavedStateHandle$SavingStateLiveData;", "T", "Landroidx/lifecycle/MutableLiveData;", PersonalSocialProfile.Attribute.HANDLE, "Landroidx/lifecycle/SavedStateHandle;", "key", "", "value", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;Ljava/lang/Object;)V", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;)V", "setValue", "", "(Ljava/lang/Object;)V", "detach", "lifecycle-viewmodel-savedstate"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
    public static final class SavingStateLiveData<T> extends MutableLiveData<T> {
        private SavedStateHandle handle;
        private String key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavingStateLiveData(SavedStateHandle savedStateHandle, String key, T t9) {
            super(t9);
            C19981l.m26525g(key, "key");
            this.key = key;
            this.handle = savedStateHandle;
        }

        public final void detach() {
            this.handle = null;
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.AbstractC9138H
        public void setValue(T value) {
            C22910b c22910b;
            SavedStateHandle savedStateHandle = this.handle;
            if (savedStateHandle != null && (c22910b = savedStateHandle.f31961b) != null) {
                c22910b.m29235a(this.key, value);
            }
            super.setValue(value);
        }

        public SavingStateLiveData(SavedStateHandle savedStateHandle, String key) {
            C19981l.m26525g(key, "key");
            this.key = key;
            this.handle = savedStateHandle;
        }
    }

    public SavedStateHandle() {
        this.f31960a = new LinkedHashMap();
        this.f31961b = new C22910b(C10086y.f36820a);
    }
}
