package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/lifecycle/Transformations$switchMap$2", "Landroidx/lifecycle/K;", "value", "", "onChanged", "(Ljava/lang/Object;)V", "Landroidx/lifecycle/H;", "liveData", "Landroidx/lifecycle/H;", "getLiveData", "()Landroidx/lifecycle/H;", "setLiveData", "(Landroidx/lifecycle/H;)V", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Transformations$switchMap$2 implements androidx.lifecycle.K {
    final /* synthetic */ androidx.lifecycle.MediatorLiveData $result;
    final /* synthetic */ p389t.a $switchMapFunction;
    private androidx.lifecycle.H liveData;

    public Transformations$switchMap$2(p389t.a r1, androidx.lifecycle.MediatorLiveData r2) {
            r0 = this;
            r0.$switchMapFunction = r1
            r0.$result = r2
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(androidx.lifecycle.MediatorLiveData r0, java.lang.Object r1) {
            kotlin.Unit r0 = onChanged$lambda$0(r0, r1)
            return r0
    }

    private static final kotlin.Unit onChanged$lambda$0(androidx.lifecycle.MediatorLiveData r0, java.lang.Object r1) {
            r0.setValue(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final androidx.lifecycle.H getLiveData() {
            r0 = this;
            androidx.lifecycle.H r0 = r0.liveData
            return r0
    }

    @Override // androidx.lifecycle.K
    public void onChanged(java.lang.Object r3) {
            r2 = this;
            t.a r0 = r2.$switchMapFunction
            java.lang.Object r3 = r0.apply(r3)
            androidx.lifecycle.H r3 = (androidx.lifecycle.H) r3
            androidx.lifecycle.H r0 = r2.liveData
            if (r0 != r3) goto Ld
            goto L28
        Ld:
            if (r0 == 0) goto L14
            androidx.lifecycle.MediatorLiveData r1 = r2.$result
            r1.removeSource(r0)
        L14:
            r2.liveData = r3
            if (r3 == 0) goto L28
            androidx.lifecycle.MediatorLiveData r2 = r2.$result
            Z.k r0 = new Z.k
            r1 = 1
            r0.<init>(r2, r1)
            androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0 r1 = new androidx.lifecycle.Transformations$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r2.addSource(r3, r1)
        L28:
            return
    }

    public final void setLiveData(androidx.lifecycle.H r1) {
            r0 = this;
            r0.liveData = r1
            return
    }
}
