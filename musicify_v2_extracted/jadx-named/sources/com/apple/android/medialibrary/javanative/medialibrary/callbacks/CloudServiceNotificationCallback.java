package com.apple.android.medialibrary.javanative.medialibrary.callbacks;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent;
import com.apple.android.medialibrary.library.C10503a;
import java.util.concurrent.atomic.AtomicLong;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Platform;
import p006A6.C0083i;
import p136G6.InterfaceC1562a;
import p239L6.SharedPreferencesOnSharedPreferenceChangeListenerC3477a;
import p494Xh.C7846b;
import p926w6.C24318a;
import p926w6.C24319b;
import p926w6.C24320c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"androidappmusic"})
public class CloudServiceNotificationCallback extends FunctionPointer {
    private InterfaceC1562a handler;

    public CloudServiceNotificationCallback(InterfaceC1562a interfaceC1562a) {
        this.handler = interfaceC1562a;
        allocate();
    }

    private native void allocate();

    public void call(@ByRef @Const CloudServiceNotificationEvent.CloudServiceNotificationEventSRef cloudServiceNotificationEventSRef) {
        C24320c c24318a;
        C24319b c24319b;
        if (this.handler == null || cloudServiceNotificationEventSRef == null || cloudServiceNotificationEventSRef.get() == null) {
            return;
        }
        C24320c.a aVarM30531a = C24320c.a.m30531a(cloudServiceNotificationEventSRef.get().eventType());
        if (aVarM30531a == C24320c.a.REVISION_NUMBER_UPDATE) {
            CloudServiceNotificationEvent.CloudServiceRevisionNumberUpdateEventSRef cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent = CloudServiceNotificationEvent.CloudServiceRevisionNumberUpdateEventSRef.castToRevisionNumberUpdateEvent(cloudServiceNotificationEventSRef);
            c24318a = new C24318a(cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.get().oldRevisionNumber(), cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.get().newRevisionNumber(), cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.get().lastCloudSyncDate());
            cloudServiceRevisionNumberUpdateEventSRefCastToRevisionNumberUpdateEvent.deallocate();
        } else {
            if (aVarM30531a == C24320c.a.ENTITY_CHANGE_EVENT) {
                CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef cloudServiceEntityChangeEventSRefCastToEntityChangeEvent = CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef.castToEntityChangeEvent(cloudServiceNotificationEventSRef);
                cloudServiceEntityChangeEventSRefCastToEntityChangeEvent.get().error().getMediaErrorCode();
                c24319b = new C24319b(cloudServiceEntityChangeEventSRefCastToEntityChangeEvent.get().result().getCloudCommandID());
            } else if (aVarM30531a == C24320c.a.FORCE_REFRESH) {
                CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef cloudServiceEntityChangeEventSRefCastToEntityChangeEvent2 = CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef.castToEntityChangeEvent(cloudServiceNotificationEventSRef);
                cloudServiceEntityChangeEventSRefCastToEntityChangeEvent2.get().eventType();
                c24319b = new C24319b(cloudServiceEntityChangeEventSRefCastToEntityChangeEvent2.get().result().getCloudCommandID());
                c24319b.f82168a = aVarM30531a;
            } else {
                c24318a = null;
            }
            c24318a = c24319b;
        }
        if (c24318a != null) {
            C10503a c10503a = (C10503a) ((C0083i) this.handler).f305b;
            c10503a.getClass();
            c24318a.f82168a.name();
            C24320c.a aVar = c24318a.f82168a;
            C24320c.a aVar2 = C24320c.a.ENTITY_CHANGE_EVENT;
            C7846b c7846b = c10503a.f38382r;
            if (aVar == aVar2 || aVar == C24320c.a.FORCE_REFRESH) {
                c7846b.m10288p();
                if (c7846b.m10288p()) {
                    c7846b.mo1744c(c24318a);
                    return;
                }
                return;
            }
            C24318a c24318a2 = (C24318a) c24318a;
            long j10 = c24318a2.f82165c;
            boolean z10 = j10 > c24318a2.f82164b;
            AtomicLong atomicLong = c10503a.f38376l;
            if (atomicLong.get() == 0 || z10) {
                atomicLong.set(j10);
                SharedPreferencesOnSharedPreferenceChangeListenerC3477a.m5401d(c10503a.f38367c).f11758a.edit().putLong("cloud_revision", j10).apply();
                c10503a.f38377m.set(c24318a2.f82166d);
            }
            c7846b.m10288p();
            if (z10 && c7846b.m10288p()) {
                c7846b.mo1744c(c24318a);
            }
        }
    }

    public CloudServiceNotificationCallback() {
        allocate();
    }
}
