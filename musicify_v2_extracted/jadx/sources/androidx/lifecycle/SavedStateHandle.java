package androidx.lifecycle;

import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f31495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p353r3.b f31496b;

    public SavedStateHandle(p064ci.c cVar) {
        this.f31495a = new LinkedHashMap();
        this.f31496b = new p353r3.b(cVar);
    }

    public final <T> T a(String key) {
        T t9;
        kotlin.jvm.internal.l.g(key, "key");
        p353r3.b bVar = this.f31496b;
        LinkedHashMap linkedHashMap = bVar.f74673a;
        LinkedHashMap linkedHashMap2 = bVar.f74676d;
        try {
            Qj.j0 j0Var = (Qj.j0) linkedHashMap2.get(key);
            if (j0Var != null && (t9 = (T) j0Var.getValue()) != null) {
                return t9;
            }
            return (T) linkedHashMap.get(key);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(key);
            bVar.f74675c.remove(key);
            linkedHashMap2.remove(key);
            return null;
        }
    }

    public final SavingStateLiveData b(String str, boolean z10, Object obj) {
        SavingStateLiveData savingStateLiveData;
        p353r3.b bVar = this.f31496b;
        if (bVar.f74676d.containsKey(str)) {
            throw new IllegalArgumentException(F9.j.c("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", str, "', but not both.").toString());
        }
        LinkedHashMap linkedHashMap = this.f31495a;
        Object obj2 = linkedHashMap.get(str);
        if (obj2 == null) {
            LinkedHashMap linkedHashMap2 = bVar.f74673a;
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

    public final void c(String key, Comparable comparable) {
        kotlin.jvm.internal.l.g(key, "key");
        if (comparable != null) {
            List<Class<? extends Object>> list = p353r3.c.f74678a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!((Class) it.next()).isInstance(comparable));
            }
            throw new IllegalArgumentException(("Can't put value with type " + comparable.getClass() + " into saved state").toString());
        }
        List<Class<? extends Object>> list2 = p353r3.c.f74678a;
        Object obj = this.f31495a.get(key);
        MutableLiveData mutableLiveData = obj instanceof MutableLiveData ? (MutableLiveData) obj : null;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(comparable);
        }
        this.f31496b.a(key, comparable);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/SavedStateHandle$SavingStateLiveData;", "T", "Landroidx/lifecycle/MutableLiveData;", PersonalSocialProfile.Attribute.HANDLE, "Landroidx/lifecycle/SavedStateHandle;", "key", "", "value", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;Ljava/lang/Object;)V", "(Landroidx/lifecycle/SavedStateHandle;Ljava/lang/String;)V", "setValue", "", "(Ljava/lang/Object;)V", "detach", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SavingStateLiveData<T> extends MutableLiveData<T> {
        private SavedStateHandle handle;
        private String key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavingStateLiveData(SavedStateHandle savedStateHandle, String key, T t9) {
            super(t9);
            kotlin.jvm.internal.l.g(key, "key");
            this.key = key;
            this.handle = savedStateHandle;
        }

        public final void detach() {
            this.handle = null;
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.H
        public void setValue(T value) {
            p353r3.b bVar;
            SavedStateHandle savedStateHandle = this.handle;
            if (savedStateHandle != null && (bVar = savedStateHandle.f31496b) != null) {
                bVar.a(this.key, value);
            }
            super.setValue(value);
        }

        public SavingStateLiveData(SavedStateHandle savedStateHandle, String key) {
            kotlin.jvm.internal.l.g(key, "key");
            this.key = key;
            this.handle = savedStateHandle;
        }
    }

    public SavedStateHandle() {
        this.f31495a = new LinkedHashMap();
        this.f31496b = new p353r3.b(p042bi.y.f36259a);
    }
}
