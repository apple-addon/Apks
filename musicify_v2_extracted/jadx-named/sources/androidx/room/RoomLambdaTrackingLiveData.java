package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p899ue.C23512a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013¨\u0006\u0014"}, m26487d2 = {"Landroidx/room/RoomLambdaTrackingLiveData;", "T", "Landroidx/room/RoomTrackingLiveData;", "Landroidx/room/w;", "database", "Landroidx/room/i;", "container", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Lo5/a;", "lambdaFunction", "<init>", "(Landroidx/room/w;Landroidx/room/i;Z[Ljava/lang/String;Loi/l;)V", "compute", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Loi/l;", "room-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class RoomLambdaTrackingLiveData<T> extends RoomTrackingLiveData<T> {
    private final InterfaceC21233l<InterfaceC21050a, T> lambdaFunction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RoomLambdaTrackingLiveData(AbstractC9504w database, C9490i container, boolean z10, String[] tableNames, InterfaceC21233l<? super InterfaceC21050a, ? extends T> lambdaFunction) {
        super(database, container, z10, tableNames, null);
        C19981l.m26525g(database, "database");
        C19981l.m26525g(container, "container");
        C19981l.m26525g(tableNames, "tableNames");
        C19981l.m26525g(lambdaFunction, "lambdaFunction");
        this.lambdaFunction = lambdaFunction;
    }

    @Override // androidx.room.RoomTrackingLiveData
    public Object compute(Continuation<? super T> continuation) {
        return C23512a.m29831k(getDatabase(), continuation, this.lambdaFunction, true, getInTransaction());
    }
}
