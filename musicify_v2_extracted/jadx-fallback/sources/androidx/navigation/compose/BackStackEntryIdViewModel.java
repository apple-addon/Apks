package androidx.navigation.compose;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/navigation/compose/BackStackEntryIdViewModel;", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/SavedStateHandle;", "handle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "onCleared", "()V", "", "IdKey", "Ljava/lang/String;", "id", "getId", "()Ljava/lang/String;", "LQ4/a;", "LL0/f;", "saveableStateHolderRef", "LQ4/a;", "getSaveableStateHolderRef", "()LQ4/a;", "setSaveableStateHolderRef", "(LQ4/a;)V", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BackStackEntryIdViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final java.lang.String IdKey;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f32406id;
    public Q4.a<L0.f> saveableStateHolderRef;

    public BackStackEntryIdViewModel(androidx.lifecycle.SavedStateHandle r3) {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "SaveableStateHolder_BackStackEntryKey"
            r2.IdKey = r0
            java.lang.Object r1 = r3.a(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L1a
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            r3.c(r0, r1)
        L1a:
            r2.f32406id = r1
            return
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f32406id
            return r0
    }

    public final Q4.a<L0.f> getSaveableStateHolderRef() {
            r0 = this;
            java.lang.String r0 = "saveableStateHolderRef"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r0 = this;
            super.onCleared()
            r0.getSaveableStateHolderRef()
            r0 = 0
            throw r0
    }

    public final void setSaveableStateHolderRef(Q4.a<L0.f> r1) {
            r0 = this;
            return
    }
}
