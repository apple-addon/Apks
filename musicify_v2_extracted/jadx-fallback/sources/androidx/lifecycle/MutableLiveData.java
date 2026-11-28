package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class MutableLiveData<T> extends androidx.lifecycle.H<T> {
    public MutableLiveData() {
            r0 = this;
            r0.<init>()
            return
    }

    public MutableLiveData(T r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.lifecycle.H
    public void postValue(T r1) {
            r0 = this;
            super.postValue(r1)
            return
    }

    @Override // androidx.lifecycle.H
    public void setValue(T r1) {
            r0 = this;
            super.setValue(r1)
            return
    }
}
