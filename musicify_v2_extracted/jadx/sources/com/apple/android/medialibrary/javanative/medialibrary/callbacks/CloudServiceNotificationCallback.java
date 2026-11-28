package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import A6.i;
import G6.a;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent;
import java.util.concurrent.atomic.AtomicLong;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p452w6.b;
import p452w6.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class CloudServiceNotificationCallback extends FunctionPointer {
    private a handler;

    public CloudServiceNotificationCallback(a aVar) {
        this.handler = aVar;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const CloudServiceNotificationEvent.CloudServiceNotificationEventSRef cloudServiceNotificationEventSRef) {
        c aVar;
        b bVar;
        if (this.handler == null || cloudServiceNotificationEventSRef == null || cloudServiceNotificationEventSRef.get() == null) {
            return;
        }
        c.a aVarA = c.a.a(cloudServiceNotificationEventSRef.get().eventType());
        if (aVarA == c.a.REVISION_NUMBER_UPDATE) {
            CloudServiceNotificationEvent.CloudServiceRevisionNumberUpdateEventSRef cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent = CloudServiceNotificationEvent.CloudServiceRevisionNumberUpdateEventSRef.castToRevisionNumberUpdateEvent(cloudServiceNotificationEventSRef);
            aVar = new p452w6.a(cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.get().oldRevisionNumber(), cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.get().newRevisionNumber(), cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.get().lastCloudSyncDate());
            cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.deallocate();
        } else {
            if (aVarA == c.a.ENTITY_CHANGE_EVENT) {
                CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef cloudServiceEntityChangeEventSRefCastToEntityChangeEvent = CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef.castToEntityChangeEvent(cloudServiceNotificationEventSRef);
                cloudServiceEntityChangeEventSRefCastToEntityChangeEvent.get().error().getMediaErrorCode();
                bVar = new b(cloudServiceEntityChangeEventSRefCastToEntityChangeEvent.get().result().getCloudCommandID());
            } else if (aVarA == c.a.FORCE_REFRESH) {
                CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef cloudServiceEntityChangeEventSRefCastToEntityChangeEvent2 = CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef.castToEntityChangeEvent(cloudServiceNotificationEventSRef);
                cloudServiceEntityChangeEventSRefCastToEntityChangeEvent2.get().eventType();
                bVar = new b(cloudServiceEntityChangeEventSRefCastToEntityChangeEvent2.get().result().getCloudCommandID());
                bVar.f80338a = aVarA;
            } else {
                aVar = null;
            }
            aVar = bVar;
        }
        if (aVar != null) {
            com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) ((i) this.handler).f342b;
            aVar2.getClass();
            aVar.f80338a.name();
            c.a aVar3 = aVar.f80338a;
            c.a aVar4 = c.a.ENTITY_CHANGE_EVENT;
            Xh.b bVar2 = aVar2.f37788r;
            if (aVar3 == aVar4 || aVar3 == c.a.FORCE_REFRESH) {
                bVar2.p();
                if (bVar2.p()) {
                    bVar2.c(aVar);
                    return;
                }
                return;
            }
            p452w6.a aVar5 = (p452w6.a) aVar;
            long j10 = aVar5.f80335c;
            boolean z10 = j10 > aVar5.f80334b;
            AtomicLong atomicLong = aVar2.l;
            if (atomicLong.get() == 0 || z10) {
                atomicLong.set(j10);
                L6.a.d(aVar2.f37774c).f11624a.edit().putLong("cloud_revision", j10).apply();
                aVar2.f37783m.set(aVar5.f80336d);
            }
            bVar2.p();
            if (z10 && bVar2.p()) {
                bVar2.c(aVar);
            }
        }
    }

    public CloudServiceNotificationCallback() {
        allocate();
    }
}
