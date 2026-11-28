package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/room/RoomLambdaTrackingLiveData;", "T", "Landroidx/room/RoomTrackingLiveData;", "Landroidx/room/w;", "database", "Landroidx/room/i;", "container", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Lo5/a;", "lambdaFunction", "<init>", "(Landroidx/room/w;Landroidx/room/i;Z[Ljava/lang/String;Loi/l;)V", "compute", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loi/l;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RoomLambdaTrackingLiveData<T> extends androidx.room.RoomTrackingLiveData<T> {
    private final p308oi.l<p295o5.a, T> lambdaFunction;

    public RoomLambdaTrackingLiveData(androidx.room.w r8, androidx.room.C2975i r9, boolean r10, java.lang.String[] r11, p308oi.l<? super p295o5.a, ? extends T> r12) {
            r7 = this;
            java.lang.String r0 = "database"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "tableNames"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "lambdaFunction"
            kotlin.jvm.internal.l.g(r12, r0)
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r1.lambdaFunction = r12
            return
    }

    @Override // androidx.room.RoomTrackingLiveData
    public java.lang.Object compute(kotlin.coroutines.Continuation<? super T> r4) {
            r3 = this;
            androidx.room.w r0 = r3.getDatabase()
            boolean r1 = r3.getInTransaction()
            oi.l<o5.a, T> r3 = r3.lambdaFunction
            r2 = 1
            java.lang.Object r3 = p423ue.a.k(r0, r4, r3, r2, r1)
            return r3
    }
}
