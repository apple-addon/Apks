package p320pa;

import Gj.w;
import Y9.e;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufKt;
import com.apple.android.music.remoteclient.generated.ContentItemProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueParticipantProtobuf;
import com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf;
import com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf;
import com.apple.android.music.remoteclient.generated.UserIdentityProtobuf;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.p;
import p042bi.v;
import p129fi.a;
import p150gi.c;
import p381sa.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f68221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f68222b = d.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PlaybackQueueProtobuf f68223c = PlaybackQueueProtobuf.newBuilder().build();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f68224d = new ArrayList();

    public d(f fVar, e eVar) {
        this.f68221a = fVar;
    }

    public static void b(String str, PlaybackQueueProtobuf queue) {
        l.g(queue, "queue");
        queue.getContentItemCount();
        List<ContentItemProtobuf> contentItemList = queue.getContentItemList();
        l.f(contentItemList, "getContentItemList(...)");
        for (ContentItemProtobuf contentItemProtobuf : contentItemList) {
            contentItemProtobuf.getIdentifier();
            contentItemProtobuf.getMetadata().getTitle();
            contentItemProtobuf.getMetadata().getSubtitle();
        }
    }

    public final void a(ContentItemProtobuf contentItemProtobuf) {
        Object next;
        String identifier;
        String identifier2;
        contentItemProtobuf.getIdentifier();
        List<ContentItemProtobuf> contentItemList = this.f68223c.getContentItemList();
        l.f(contentItemList, "getContentItemList(...)");
        Iterator<T> it = contentItemList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            identifier = ((ContentItemProtobuf) next).getIdentifier();
            identifier2 = contentItemProtobuf.getIdentifier();
            l.f(identifier2, "getIdentifier(...)");
        } while (identifier.compareTo(identifier2) != 0);
        ContentItemProtobuf contentItemProtobuf2 = (ContentItemProtobuf) next;
        int iIndexOf = this.f68223c.getContentItemList().indexOf(contentItemProtobuf2);
        if (contentItemProtobuf2 != null) {
            contentItemProtobuf2.getIdentifier();
            this.f68223c = this.f68223c.toBuilder().setContentItem(iIndexOf, contentItemProtobuf2.toBuilder().mergeFrom(contentItemProtobuf).build()).build();
        } else {
            contentItemProtobuf.getIdentifier();
            synchronized (this) {
                this.f68224d.add(contentItemProtobuf);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:29:0x0122  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x014d, code lost:
    
        if (r0 == r3) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x014d -> B:13:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable c(int r18, boolean r19, boolean r20, java.util.ArrayList r21, p150gi.c r22) {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p320pa.d.c(int, boolean, boolean, java.util.ArrayList, gi.c):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf] */
    /* JADX WARN: Type inference failed for: r4v12, types: [T, com.apple.android.music.remoteclient.generated.ContentItemProtobuf, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    public final Object d(int i10, c cVar) {
        b bVar;
        F f10;
        d dVar;
        T t9;
        F f11;
        Object next;
        T t10;
        String identifier;
        String identifier2;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i11 = bVar.f68209f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f68209f = i11 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        b bVar2 = bVar;
        Object obj = bVar2.f68207d;
        a aVar = a.COROUTINE_SUSPENDED;
        int i12 = bVar2.f68209f;
        if (i12 == 0) {
            r.b(obj);
            synchronized (this) {
                this.f68224d.clear();
                Unit unit = Unit.f62964a;
            }
            List<ContentItemProtobuf> contentItemList = this.f68223c.getContentItemList();
            l.f(contentItemList, "getContentItemList(...)");
            List<ContentItemProtobuf> list = contentItemList;
            ArrayList arrayList = new ArrayList(p.A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ContentItemProtobuf) it.next()).getIdentifier());
            }
            PlaybackQueueProtobuf prevQueue = this.f68223c;
            l.f(prevQueue, "prevQueue");
            b("Old queue", prevQueue);
            F f12 = new F();
            bVar2.f68204a = this;
            bVar2.f68205b = f12;
            bVar2.f68206c = f12;
            bVar2.f68209f = 1;
            Serializable serializableC = c(i10, true, true, arrayList, bVar2);
            if (serializableC == aVar) {
                return aVar;
            }
            f10 = f12;
            dVar = this;
            t9 = serializableC;
            f11 = f10;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f11 = bVar2.f68206c;
            f10 = bVar2.f68205b;
            dVar = bVar2.f68204a;
            r.b(obj);
            t9 = obj;
        }
        f11.f62969a = t9;
        PlaybackQueueProtobuf playbackQueueProtobuf = (PlaybackQueueProtobuf) f10.f62969a;
        dVar.getClass();
        b("Downloaded queue", playbackQueueProtobuf);
        int contentItemCount = ((PlaybackQueueProtobuf) f10.f62969a).getContentItemCount();
        for (int i13 = 0; i13 < contentItemCount; i13++) {
            F f13 = new F();
            f13.f62969a = ((PlaybackQueueProtobuf) f10.f62969a).getContentItemList().get(i13);
            List<ContentItemProtobuf> contentItemList2 = dVar.f68223c.getContentItemList();
            l.f(contentItemList2, "getContentItemList(...)");
            Iterator<T> it2 = contentItemList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                identifier = ((ContentItemProtobuf) next).getIdentifier();
                identifier2 = ((ContentItemProtobuf) f13.f62969a).getIdentifier();
                l.f(identifier2, "getIdentifier(...)");
            } while (identifier.compareTo(identifier2) != 0);
            ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) next;
            if (contentItemProtobuf != null) {
                T element = f13.f62969a;
                l.f(element, "element");
                ?? Build = contentItemProtobuf.toBuilder().mergeFrom((ContentItemProtobuf) element).build();
                l.f(Build, "build(...)");
                f13.f62969a = Build;
                if (Build.hasAssociatedParticipantIdentifier()) {
                    boolean zHasAssociatedParticipantIdentifier = Build.hasAssociatedParticipantIdentifier();
                    ContentItemProtobuf contentItemProtobufBuild = Build;
                    if (zHasAssociatedParticipantIdentifier) {
                        String associatedParticipantIdentifier = Build.getAssociatedParticipantIdentifier();
                        l.f(associatedParticipantIdentifier, "getAssociatedParticipantIdentifier(...)");
                        contentItemProtobufBuild = Build;
                        if (w.E(associatedParticipantIdentifier, "sp.", true)) {
                            ContentItemProtobuf.Builder builder = Build.toBuilder();
                            ContentItemMetadataProtobufKt.Dsl.Companion companion = ContentItemMetadataProtobufKt.Dsl.INSTANCE;
                            ContentItemMetadataProtobuf.Builder builderNewBuilder = ContentItemMetadataProtobuf.newBuilder();
                            l.f(builderNewBuilder, "newBuilder(...)");
                            ContentItemMetadataProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
                            dsl_create.setParticipantIdentifier(Build.getAssociatedParticipantIdentifier());
                            contentItemProtobufBuild = builder.mergeMetadata(dsl_create._build()).build();
                        }
                    }
                    PlayerClientParticipantsUpdateMessageProtobuf queueAttributions = dVar.f68221a.l;
                    l.f(queueAttributions, "queueAttributions");
                    List<PlaybackQueueParticipantProtobuf> participantsList = queueAttributions.getParticipantsList();
                    l.f(participantsList, "getParticipantsList(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : participantsList) {
                        PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf = (PlaybackQueueParticipantProtobuf) obj2;
                        if (l.c(playbackQueueParticipantProtobuf.getIdentifier(), contentItemProtobufBuild.getAssociatedParticipantIdentifier()) || l.c(playbackQueueParticipantProtobuf.getIdentity().getIdentifier(), contentItemProtobufBuild.getAssociatedParticipantIdentifier())) {
                            arrayList2.add(obj2);
                        }
                    }
                    PlaybackQueueParticipantProtobuf playbackQueueParticipantProtobuf2 = (PlaybackQueueParticipantProtobuf) v.d0(arrayList2);
                    if (playbackQueueParticipantProtobuf2 != null) {
                        ContentItemProtobuf.Builder builder2 = contentItemProtobufBuild.toBuilder();
                        ContentItemMetadataProtobufKt.Dsl.Companion companion2 = ContentItemMetadataProtobufKt.Dsl.INSTANCE;
                        ContentItemMetadataProtobuf.Builder builderNewBuilder2 = ContentItemMetadataProtobuf.newBuilder();
                        l.f(builderNewBuilder2, "newBuilder(...)");
                        ContentItemMetadataProtobufKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                        String displayName = playbackQueueParticipantProtobuf2.getIdentity().getDisplayName();
                        if (displayName == null) {
                            displayName = "";
                        }
                        dsl_create2.setParticipantName(displayName);
                        dsl_create2.setParticipantIdentifier(playbackQueueParticipantProtobuf2.getIdentity().getIdentifier());
                        dsl_create2.setIsResolvableParticipant(playbackQueueParticipantProtobuf2.getIdentity().getType() == UserIdentityProtobuf.UserIdentityType.ResolvableIdentity);
                        ContentItemProtobuf contentItemProtobufBuild2 = builder2.mergeMetadata(dsl_create2._build()).build();
                        l.f(contentItemProtobufBuild2, "build(...)");
                        t10 = contentItemProtobufBuild2;
                    } else {
                        queueAttributions.getParticipantsCount();
                        contentItemProtobufBuild.getIdentifier();
                        contentItemProtobufBuild.getAssociatedParticipantIdentifier();
                        t10 = contentItemProtobufBuild;
                    }
                } else {
                    Build.getIdentifier();
                    t10 = Build;
                }
                f13.f62969a = t10;
                f10.f62969a = ((PlaybackQueueProtobuf) f10.f62969a).toBuilder().setContentItem(i13, (ContentItemProtobuf) f13.f62969a).build();
            }
        }
        b("Processed queue", (PlaybackQueueProtobuf) f10.f62969a);
        dVar.f68223c = (PlaybackQueueProtobuf) f10.f62969a;
        synchronized (dVar) {
            try {
                dVar.f68224d.size();
                Iterator it3 = v.M0(dVar.f68224d).iterator();
                while (it3.hasNext()) {
                    dVar.a((ContentItemProtobuf) it3.next());
                }
                dVar.f68224d.clear();
                Unit unit2 = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f10.f62969a;
    }
}
