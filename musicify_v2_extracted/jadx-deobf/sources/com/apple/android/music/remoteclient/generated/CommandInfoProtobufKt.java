package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.model.notifications.InappNotificationsDB;
import com.google.protobuf.InterfaceC18020w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p607dh.AbstractC18156b;
import p607dh.C18155a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CommandInfoProtobufKt {
    public static final CommandInfoProtobufKt INSTANCE = new CommandInfoProtobufKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 ¯\u00022\u00020\u0001:\u0014¯\u0002°\u0002±\u0002²\u0002³\u0002´\u0002µ\u0002¶\u0002·\u0002¸\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000bJ\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u000eJ'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\n¢\u0006\u0004\b\u001a\u0010\u0018J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0087\n¢\u0006\u0004\b!\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u000bJ\r\u0010+\u001a\u00020\f¢\u0006\u0004\b+\u0010\u000eJ\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u000bJ\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010\u000eJ\r\u0010.\u001a\u00020\t¢\u0006\u0004\b.\u0010\u000bJ\r\u0010/\u001a\u00020\f¢\u0006\u0004\b/\u0010\u000eJ\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u000bJ\r\u00101\u001a\u00020\f¢\u0006\u0004\b1\u0010\u000eJ'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u0006\u0010\u0016\u001a\u000202H\u0007¢\u0006\u0004\b4\u00105J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u0006\u0010\u0016\u001a\u000202H\u0087\n¢\u0006\u0004\b6\u00105J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002020\u001cH\u0007¢\u0006\u0004\b7\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002020\u001cH\u0087\n¢\u0006\u0004\b8\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u000202H\u0087\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u0013H\u0007¢\u0006\u0004\b;\u0010(J\r\u0010<\u001a\u00020\t¢\u0006\u0004\b<\u0010\u000bJ\r\u0010=\u001a\u00020\f¢\u0006\u0004\b=\u0010\u000eJ\r\u0010>\u001a\u00020\t¢\u0006\u0004\b>\u0010\u000bJ\r\u0010?\u001a\u00020\f¢\u0006\u0004\b?\u0010\u000eJ\r\u0010@\u001a\u00020\t¢\u0006\u0004\b@\u0010\u000bJ\r\u0010A\u001a\u00020\f¢\u0006\u0004\bA\u0010\u000eJ\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010\u000bJ\r\u0010C\u001a\u00020\f¢\u0006\u0004\bC\u0010\u000eJ\r\u0010D\u001a\u00020\t¢\u0006\u0004\bD\u0010\u000bJ\r\u0010E\u001a\u00020\f¢\u0006\u0004\bE\u0010\u000eJ\r\u0010F\u001a\u00020\t¢\u0006\u0004\bF\u0010\u000bJ\r\u0010G\u001a\u00020\f¢\u0006\u0004\bG\u0010\u000eJ\r\u0010H\u001a\u00020\t¢\u0006\u0004\bH\u0010\u000bJ\r\u0010I\u001a\u00020\f¢\u0006\u0004\bI\u0010\u000eJ'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0007¢\u0006\u0004\bK\u0010LJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0087\n¢\u0006\u0004\bM\u0010LJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\"0\u001cH\u0007¢\u0006\u0004\bN\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\"0\u001cH\u0087\n¢\u0006\u0004\bO\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"H\u0087\u0002¢\u0006\u0004\bP\u0010QJ\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u0013H\u0007¢\u0006\u0004\bR\u0010(J'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0007¢\u0006\u0004\bU\u0010VJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0087\n¢\u0006\u0004\bW\u0010VJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020S0\u001cH\u0007¢\u0006\u0004\bX\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020S0\u001cH\u0087\n¢\u0006\u0004\bY\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020SH\u0087\u0002¢\u0006\u0004\bZ\u0010[J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u0013H\u0007¢\u0006\u0004\b\\\u0010(J'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0007¢\u0006\u0004\b^\u0010LJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u0006\u0010\u0016\u001a\u00020\"H\u0087\n¢\u0006\u0004\b_\u0010LJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\"0\u001cH\u0007¢\u0006\u0004\b`\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\"0\u001cH\u0087\n¢\u0006\u0004\ba\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"H\u0087\u0002¢\u0006\u0004\bb\u0010QJ\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u0013H\u0007¢\u0006\u0004\bc\u0010(J\r\u0010d\u001a\u00020\t¢\u0006\u0004\bd\u0010\u000bJ\r\u0010e\u001a\u00020\f¢\u0006\u0004\be\u0010\u000eJ\r\u0010f\u001a\u00020\t¢\u0006\u0004\bf\u0010\u000bJ\r\u0010g\u001a\u00020\f¢\u0006\u0004\bg\u0010\u000eJ'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0007¢\u0006\u0004\bi\u0010VJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0087\n¢\u0006\u0004\bj\u0010VJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020S0\u001cH\u0007¢\u0006\u0004\bk\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020S0\u001cH\u0087\n¢\u0006\u0004\bl\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020SH\u0087\u0002¢\u0006\u0004\bm\u0010[J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u0013H\u0007¢\u0006\u0004\bn\u0010(J'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0007¢\u0006\u0004\bp\u0010VJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u0006\u0010\u0016\u001a\u00020SH\u0087\n¢\u0006\u0004\bq\u0010VJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020S0\u001cH\u0007¢\u0006\u0004\br\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020S0\u001cH\u0087\n¢\u0006\u0004\bs\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020SH\u0087\u0002¢\u0006\u0004\bt\u0010[J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u0013H\u0007¢\u0006\u0004\bu\u0010(J\r\u0010v\u001a\u00020\t¢\u0006\u0004\bv\u0010\u000bJ\r\u0010w\u001a\u00020\f¢\u0006\u0004\bw\u0010\u000eJ\r\u0010x\u001a\u00020\t¢\u0006\u0004\bx\u0010\u000bJ\r\u0010y\u001a\u00020\f¢\u0006\u0004\by\u0010\u000eJ'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u0006\u0010\u0016\u001a\u00020zH\u0007¢\u0006\u0004\b|\u0010}J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u0006\u0010\u0016\u001a\u00020zH\u0087\n¢\u0006\u0004\b~\u0010}J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020z0\u001cH\u0007¢\u0006\u0004\b\u007f\u0010\u001fJ/\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020z0\u001cH\u0087\n¢\u0006\u0005\b\u0080\u0001\u0010\u001fJ2\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020zH\u0087\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J \u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u0013H\u0007¢\u0006\u0005\b\u0083\u0001\u0010(J\u000f\u0010\u0084\u0001\u001a\u00020\t¢\u0006\u0005\b\u0084\u0001\u0010\u000bJ\u000f\u0010\u0085\u0001\u001a\u00020\f¢\u0006\u0005\b\u0085\u0001\u0010\u000eJ,\u0010\u0019\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\u0007\u0010\u0016\u001a\u00030\u0086\u0001H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J-\u0010\u001b\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\u0007\u0010\u0016\u001a\u00030\u0086\u0001H\u0087\n¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J1\u0010 \u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\r\u0010\u001d\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u001cH\u0007¢\u0006\u0005\b\u008b\u0001\u0010\u001fJ2\u0010\u001b\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\r\u0010\u001d\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u001cH\u0087\n¢\u0006\u0005\b\u008c\u0001\u0010\u001fJ5\u0010&\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00132\u0006\u0010#\u001a\u00020\"2\u0007\u0010\u0016\u001a\u00030\u0086\u0001H\u0087\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\"\u0010)\u001a\u00020\t*\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u0013H\u0007¢\u0006\u0005\b\u008f\u0001\u0010(J\u000f\u0010\u0090\u0001\u001a\u00020\t¢\u0006\u0005\b\u0090\u0001\u0010\u000bJ\u000f\u0010\u0091\u0001\u001a\u00020\f¢\u0006\u0005\b\u0091\u0001\u0010\u000eJ\u000f\u0010\u0092\u0001\u001a\u00020\t¢\u0006\u0005\b\u0092\u0001\u0010\u000bJ\u000f\u0010\u0093\u0001\u001a\u00020\f¢\u0006\u0005\b\u0093\u0001\u0010\u000eJ\u000f\u0010\u0094\u0001\u001a\u00020\t¢\u0006\u0005\b\u0094\u0001\u0010\u000bJ\u000f\u0010\u0095\u0001\u001a\u00020\f¢\u0006\u0005\b\u0095\u0001\u0010\u000eJ\u000f\u0010\u0096\u0001\u001a\u00020\t¢\u0006\u0005\b\u0096\u0001\u0010\u000bJ\u000f\u0010\u0097\u0001\u001a\u00020\f¢\u0006\u0005\b\u0097\u0001\u0010\u000eJ\u000f\u0010\u0098\u0001\u001a\u00020\t¢\u0006\u0005\b\u0098\u0001\u0010\u000bJ\u000f\u0010\u0099\u0001\u001a\u00020\f¢\u0006\u0005\b\u0099\u0001\u0010\u000eJ\u000f\u0010\u009a\u0001\u001a\u00020\t¢\u0006\u0005\b\u009a\u0001\u0010\u000bJ\u000f\u0010\u009b\u0001\u001a\u00020\f¢\u0006\u0005\b\u009b\u0001\u0010\u000eJ\u000f\u0010\u009c\u0001\u001a\u00020\t¢\u0006\u0005\b\u009c\u0001\u0010\u000bJ\u000f\u0010\u009d\u0001\u001a\u00020\f¢\u0006\u0005\b\u009d\u0001\u0010\u000eJ\u000f\u0010\u009e\u0001\u001a\u00020\t¢\u0006\u0005\b\u009e\u0001\u0010\u000bJ\u000f\u0010\u009f\u0001\u001a\u00020\f¢\u0006\u0005\b\u009f\u0001\u0010\u000eJ\u000f\u0010 \u0001\u001a\u00020\t¢\u0006\u0005\b \u0001\u0010\u000bJ\u000f\u0010¡\u0001\u001a\u00020\f¢\u0006\u0005\b¡\u0001\u0010\u000eJ\u000f\u0010¢\u0001\u001a\u00020\t¢\u0006\u0005\b¢\u0001\u0010\u000bJ\u000f\u0010£\u0001\u001a\u00020\f¢\u0006\u0005\b£\u0001\u0010\u000eR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010¤\u0001R+\u0010ª\u0001\u001a\u00030¥\u00012\u0007\u0010\u0016\u001a\u00030¥\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R(\u0010®\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b«\u0001\u0010\u000e\"\u0006\b¬\u0001\u0010\u00ad\u0001R(\u0010±\u0001\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b¯\u0001\u0010\u000e\"\u0006\b°\u0001\u0010\u00ad\u0001R \u0010´\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00138F¢\u0006\b\u001a\u0006\b²\u0001\u0010³\u0001R)\u0010¹\u0001\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001R)\u0010¼\u0001\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bº\u0001\u0010¶\u0001\"\u0006\b»\u0001\u0010¸\u0001R)\u0010Á\u0001\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R)\u0010Ä\u0001\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÂ\u0001\u0010¾\u0001\"\u0006\bÃ\u0001\u0010À\u0001R \u0010Æ\u0001\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002030\u00138F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010³\u0001R+\u0010Ì\u0001\u001a\u00030Ç\u00012\u0007\u0010\u0016\u001a\u00030Ç\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R+\u0010Ò\u0001\u001a\u00030Í\u00012\u0007\u0010\u0016\u001a\u00030Í\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÎ\u0001\u0010Ï\u0001\"\u0006\bÐ\u0001\u0010Ñ\u0001R)\u0010×\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R)\u0010Ú\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bØ\u0001\u0010Ô\u0001\"\u0006\bÙ\u0001\u0010Ö\u0001R)\u0010Ý\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÛ\u0001\u0010Ô\u0001\"\u0006\bÜ\u0001\u0010Ö\u0001R)\u0010à\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÞ\u0001\u0010Ô\u0001\"\u0006\bß\u0001\u0010Ö\u0001R)\u0010ã\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bá\u0001\u0010Ô\u0001\"\u0006\bâ\u0001\u0010Ö\u0001R \u0010å\u0001\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020J0\u00138F¢\u0006\b\u001a\u0006\bä\u0001\u0010³\u0001R \u0010ç\u0001\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0\u00138F¢\u0006\b\u001a\u0006\bæ\u0001\u0010³\u0001R \u0010é\u0001\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020]0\u00138F¢\u0006\b\u001a\u0006\bè\u0001\u0010³\u0001R)\u0010ì\u0001\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bê\u0001\u0010Ô\u0001\"\u0006\bë\u0001\u0010Ö\u0001R)\u0010ï\u0001\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bí\u0001\u0010¾\u0001\"\u0006\bî\u0001\u0010À\u0001R \u0010ñ\u0001\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020h0\u00138F¢\u0006\b\u001a\u0006\bð\u0001\u0010³\u0001R \u0010ó\u0001\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020o0\u00138F¢\u0006\b\u001a\u0006\bò\u0001\u0010³\u0001R)\u0010ö\u0001\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bô\u0001\u0010¶\u0001\"\u0006\bõ\u0001\u0010¸\u0001R)\u0010û\u0001\u001a\u00020z2\u0006\u0010\u0016\u001a\u00020z8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R \u0010ý\u0001\u001a\u000e\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00020{0\u00138F¢\u0006\b\u001a\u0006\bü\u0001\u0010³\u0001R+\u0010\u0083\u0002\u001a\u00030þ\u00012\u0007\u0010\u0016\u001a\u00030þ\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\bÿ\u0001\u0010\u0080\u0002\"\u0006\b\u0081\u0002\u0010\u0082\u0002R\"\u0010\u0085\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0086\u0001\u0012\u0005\u0012\u00030\u0087\u00010\u00138F¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010³\u0001R+\u0010\u008b\u0002\u001a\u00030\u0086\u00022\u0007\u0010\u0016\u001a\u00030\u0086\u00028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002\"\u0006\b\u0089\u0002\u0010\u008a\u0002R\u001b\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u0086\u0002*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002R(\u0010\u0091\u0002\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u008f\u0002\u0010\u000e\"\u0006\b\u0090\u0002\u0010\u00ad\u0001R)\u0010\u0094\u0002\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0002\u0010¾\u0001\"\u0006\b\u0093\u0002\u0010À\u0001R)\u0010\u0097\u0002\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0095\u0002\u0010¾\u0001\"\u0006\b\u0096\u0002\u0010À\u0001R)\u0010\u009a\u0002\u001a\u0002022\u0006\u0010\u0016\u001a\u0002028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0098\u0002\u0010¾\u0001\"\u0006\b\u0099\u0002\u0010À\u0001R(\u0010\u009d\u0002\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\u009b\u0002\u0010\u000e\"\u0006\b\u009c\u0002\u0010\u00ad\u0001R)\u0010¢\u0002\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00148G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002\"\u0006\b \u0002\u0010¡\u0002R+\u0010¨\u0002\u001a\u00030£\u00022\u0007\u0010\u0016\u001a\u00030£\u00028G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R)\u0010«\u0002\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00148G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b©\u0002\u0010\u009f\u0002\"\u0006\bª\u0002\u0010¡\u0002R)\u0010®\u0002\u001a\u00020S2\u0006\u0010\u0016\u001a\u00020S8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¬\u0002\u0010¶\u0001\"\u0006\b\u00ad\u0002\u0010¸\u0001¨\u0006¹\u0002"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;", "", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;", "_builder", "<init>", "(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;)V", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;", "_build", "()Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf;", "", "clearCommand", "()V", "", "hasCommand", "()Z", "clearEnabled", "hasEnabled", "clearActive", "hasActive", "Ldh/a;", "", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$PreferredIntervalProxy;", "value", "addPreferredInterval", "(Ldh/a;D)V", "add", "plusAssignPreferredInterval", "plusAssign", "", "values", "addAllPreferredInterval", "(Ldh/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllPreferredInterval", "", "index", "setPreferredInterval", "(Ldh/a;ID)V", "set", "clearPreferredInterval", "(Ldh/a;)V", "clear", "clearLocalizedTitle", "hasLocalizedTitle", "clearLocalizedShortTitle", "hasLocalizedShortTitle", "clearMinimumRating", "hasMinimumRating", "clearMaximumRating", "hasMaximumRating", "", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedRateProxy;", "addSupportedRate", "(Ldh/a;F)V", "plusAssignSupportedRate", "addAllSupportedRate", "plusAssignAllSupportedRate", "setSupportedRate", "(Ldh/a;IF)V", "clearSupportedRate", "clearRepeatMode", "hasRepeatMode", "clearShuffleMode", "hasShuffleMode", "clearPresentationStyle", "hasPresentationStyle", "clearSkipInterval", "hasSkipInterval", "clearNumAvailableSkips", "hasNumAvailableSkips", "clearSkipFrequency", "hasSkipFrequency", "clearCanScrub", "hasCanScrub", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackQueueTypesProxy;", "addSupportedPlaybackQueueTypes", "(Ldh/a;I)V", "plusAssignSupportedPlaybackQueueTypes", "addAllSupportedPlaybackQueueTypes", "plusAssignAllSupportedPlaybackQueueTypes", "setSupportedPlaybackQueueTypes", "(Ldh/a;II)V", "clearSupportedPlaybackQueueTypes", "", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedCustomQueueIdentifierProxy;", "addSupportedCustomQueueIdentifier", "(Ldh/a;Ljava/lang/String;)V", "plusAssignSupportedCustomQueueIdentifier", "addAllSupportedCustomQueueIdentifier", "plusAssignAllSupportedCustomQueueIdentifier", "setSupportedCustomQueueIdentifier", "(Ldh/a;ILjava/lang/String;)V", "clearSupportedCustomQueueIdentifier", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedInsertionPositionsProxy;", "addSupportedInsertionPositions", "plusAssignSupportedInsertionPositions", "addAllSupportedInsertionPositions", "plusAssignAllSupportedInsertionPositions", "setSupportedInsertionPositions", "clearSupportedInsertionPositions", "clearUpNextItemCount", "hasUpNextItemCount", "clearPreferredPlaybackRate", "hasPreferredPlaybackRate", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionTypesProxy;", "addSupportedPlaybackSessionTypes", "plusAssignSupportedPlaybackSessionTypes", "addAllSupportedPlaybackSessionTypes", "plusAssignAllSupportedPlaybackSessionTypes", "setSupportedPlaybackSessionTypes", "clearSupportedPlaybackSessionTypes", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$CurrentPlaybackSessionTypesProxy;", "addCurrentPlaybackSessionTypes", "plusAssignCurrentPlaybackSessionTypes", "addAllCurrentPlaybackSessionTypes", "plusAssignAllCurrentPlaybackSessionTypes", "setCurrentPlaybackSessionTypes", "clearCurrentPlaybackSessionTypes", "clearPlaybackSessionIdentifier", "hasPlaybackSessionIdentifier", "clearCurrentQueueEndAction", "hasCurrentQueueEndAction", "Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedQueueEndActionsProxy;", "addSupportedQueueEndActions", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V", "plusAssignSupportedQueueEndActions", "addAllSupportedQueueEndActions", "plusAssignAllSupportedQueueEndActions", "setSupportedQueueEndActions", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V", "clearSupportedQueueEndActions", "clearDisabledReason", "hasDisabledReason", "Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionIdentifiersProxy;", "addSupportedPlaybackSessionIdentifiers", "(Ldh/a;Lcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V", "plusAssignSupportedPlaybackSessionIdentifiers", "addAllSupportedPlaybackSessionIdentifiers", "plusAssignAllSupportedPlaybackSessionIdentifiers", "setSupportedPlaybackSessionIdentifiers", "(Ldh/a;ILcom/apple/android/music/remoteclient/generated/PreloadedPlaybackSessionInfo;)V", "clearSupportedPlaybackSessionIdentifiers", "clearProactiveCommandOptions", "hasProactiveCommandOptions", "clearVocalsControlActive", "hasVocalsControlActive", "clearVocalsControlLevel", "hasVocalsControlLevel", "clearVocalsControlMaxLevel", "hasVocalsControlMaxLevel", "clearVocalsControlMinLevel", "hasVocalsControlMinLevel", "clearVocalsControlContinuous", "hasVocalsControlContinuous", "clearSleepTimerTime", "hasSleepTimerTime", "clearSleepTimerStopMode", "hasSleepTimerStopMode", "clearSleepTimerFireDate", "hasSleepTimerFireDate", "clearTailInsertionContentItemID", "hasTailInsertionContentItemID", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;", "Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;", "getCommand", "()Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;", "setCommand", "(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_COMMAND, "getEnabled", "setEnabled", "(Z)V", "enabled", "getActive", "setActive", "active", "getPreferredInterval", "()Ldh/a;", "preferredInterval", "getLocalizedTitle", "()Ljava/lang/String;", "setLocalizedTitle", "(Ljava/lang/String;)V", "localizedTitle", "getLocalizedShortTitle", "setLocalizedShortTitle", "localizedShortTitle", "getMinimumRating", "()F", "setMinimumRating", "(F)V", "minimumRating", "getMaximumRating", "setMaximumRating", "maximumRating", "getSupportedRate", "supportedRate", "Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "getRepeatMode", "()Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;", "setRepeatMode", "(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)V", "repeatMode", "Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "getShuffleMode", "()Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;", "setShuffleMode", "(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V", "shuffleMode", "getPresentationStyle", "()I", "setPresentationStyle", "(I)V", "presentationStyle", "getSkipInterval", "setSkipInterval", "skipInterval", "getNumAvailableSkips", "setNumAvailableSkips", "numAvailableSkips", "getSkipFrequency", "setSkipFrequency", "skipFrequency", "getCanScrub", "setCanScrub", "canScrub", "getSupportedPlaybackQueueTypes", "supportedPlaybackQueueTypes", "getSupportedCustomQueueIdentifier", "supportedCustomQueueIdentifier", "getSupportedInsertionPositions", "supportedInsertionPositions", "getUpNextItemCount", "setUpNextItemCount", "upNextItemCount", "getPreferredPlaybackRate", "setPreferredPlaybackRate", "preferredPlaybackRate", "getSupportedPlaybackSessionTypes", "supportedPlaybackSessionTypes", "getCurrentPlaybackSessionTypes", "currentPlaybackSessionTypes", "getPlaybackSessionIdentifier", "setPlaybackSessionIdentifier", "playbackSessionIdentifier", "getCurrentQueueEndAction", "()Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;", "setCurrentQueueEndAction", "(Lcom/apple/android/music/remoteclient/generated/QueueEndActionProtobuf;)V", "currentQueueEndAction", "getSupportedQueueEndActions", "supportedQueueEndActions", "Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;", "getDisabledReason", "()Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;", "setDisabledReason", "(Lcom/apple/android/music/remoteclient/generated/DisabledReasonProtobuf;)V", "disabledReason", "getSupportedPlaybackSessionIdentifiers", "supportedPlaybackSessionIdentifiers", "Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "getProactiveCommandOptions", "()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "setProactiveCommandOptions", "(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V", "proactiveCommandOptions", "getProactiveCommandOptionsOrNull", "(Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;", "proactiveCommandOptionsOrNull", "getVocalsControlActive", "setVocalsControlActive", "vocalsControlActive", "getVocalsControlLevel", "setVocalsControlLevel", "vocalsControlLevel", "getVocalsControlMaxLevel", "setVocalsControlMaxLevel", "vocalsControlMaxLevel", "getVocalsControlMinLevel", "setVocalsControlMinLevel", "vocalsControlMinLevel", "getVocalsControlContinuous", "setVocalsControlContinuous", "vocalsControlContinuous", "getSleepTimerTime", "()D", "setSleepTimerTime", "(D)V", "sleepTimerTime", "Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;", "getSleepTimerStopMode", "()Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;", "setSleepTimerStopMode", "(Lcom/apple/android/music/remoteclient/generated/SleepTimerStopModeProtobuf;)V", "sleepTimerStopMode", "getSleepTimerFireDate", "setSleepTimerFireDate", "sleepTimerFireDate", "getTailInsertionContentItemID", "setTailInsertionContentItemID", "tailInsertionContentItemID", "Companion", "PreferredIntervalProxy", "SupportedRateProxy", "SupportedPlaybackQueueTypesProxy", "SupportedCustomQueueIdentifierProxy", "SupportedInsertionPositionsProxy", "SupportedPlaybackSessionTypesProxy", "CurrentPlaybackSessionTypesProxy", "SupportedQueueEndActionsProxy", "SupportedPlaybackSessionIdentifiersProxy", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final CommandInfoProtobuf.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobuf$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(CommandInfoProtobuf.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$CurrentPlaybackSessionTypesProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class CurrentPlaybackSessionTypesProxy extends AbstractC18156b {
            private CurrentPlaybackSessionTypesProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$PreferredIntervalProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class PreferredIntervalProxy extends AbstractC18156b {
            private PreferredIntervalProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedCustomQueueIdentifierProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SupportedCustomQueueIdentifierProxy extends AbstractC18156b {
            private SupportedCustomQueueIdentifierProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedInsertionPositionsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SupportedInsertionPositionsProxy extends AbstractC18156b {
            private SupportedInsertionPositionsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackQueueTypesProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SupportedPlaybackQueueTypesProxy extends AbstractC18156b {
            private SupportedPlaybackQueueTypesProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionIdentifiersProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SupportedPlaybackSessionIdentifiersProxy extends AbstractC18156b {
            private SupportedPlaybackSessionIdentifiersProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedPlaybackSessionTypesProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SupportedPlaybackSessionTypesProxy extends AbstractC18156b {
            private SupportedPlaybackSessionTypesProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedQueueEndActionsProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SupportedQueueEndActionsProxy extends AbstractC18156b {
            private SupportedQueueEndActionsProxy() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/CommandInfoProtobufKt$Dsl$SupportedRateProxy;", "Ldh/b;", "<init>", "()V", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class SupportedRateProxy extends AbstractC18156b {
            private SupportedRateProxy() {
            }
        }

        public /* synthetic */ Dsl(CommandInfoProtobuf.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ CommandInfoProtobuf _build() {
            CommandInfoProtobuf commandInfoProtobufBuild = this._builder.build();
            C19981l.m26524f(commandInfoProtobufBuild, "build(...)");
            return commandInfoProtobufBuild;
        }

        public final /* synthetic */ void addAllCurrentPlaybackSessionTypes(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllCurrentPlaybackSessionTypes(values);
        }

        public final /* synthetic */ void addAllPreferredInterval(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllPreferredInterval(values);
        }

        public final /* synthetic */ void addAllSupportedCustomQueueIdentifier(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSupportedCustomQueueIdentifier(values);
        }

        public final /* synthetic */ void addAllSupportedInsertionPositions(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSupportedInsertionPositions(values);
        }

        public final /* synthetic */ void addAllSupportedPlaybackQueueTypes(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSupportedPlaybackQueueTypes(values);
        }

        public final /* synthetic */ void addAllSupportedPlaybackSessionIdentifiers(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSupportedPlaybackSessionIdentifiers(values);
        }

        public final /* synthetic */ void addAllSupportedPlaybackSessionTypes(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSupportedPlaybackSessionTypes(values);
        }

        public final /* synthetic */ void addAllSupportedQueueEndActions(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSupportedQueueEndActions(values);
        }

        public final /* synthetic */ void addAllSupportedRate(C18155a c18155a, Iterable values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            this._builder.addAllSupportedRate(values);
        }

        public final /* synthetic */ void addCurrentPlaybackSessionTypes(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addCurrentPlaybackSessionTypes(value);
        }

        public final /* synthetic */ void addPreferredInterval(C18155a c18155a, double d10) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.addPreferredInterval(d10);
        }

        public final /* synthetic */ void addSupportedCustomQueueIdentifier(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addSupportedCustomQueueIdentifier(value);
        }

        public final /* synthetic */ void addSupportedInsertionPositions(C18155a c18155a, int i10) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.addSupportedInsertionPositions(i10);
        }

        public final /* synthetic */ void addSupportedPlaybackQueueTypes(C18155a c18155a, int i10) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.addSupportedPlaybackQueueTypes(i10);
        }

        public final /* synthetic */ void addSupportedPlaybackSessionIdentifiers(C18155a c18155a, PreloadedPlaybackSessionInfo value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addSupportedPlaybackSessionIdentifiers(value);
        }

        public final /* synthetic */ void addSupportedPlaybackSessionTypes(C18155a c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addSupportedPlaybackSessionTypes(value);
        }

        public final /* synthetic */ void addSupportedQueueEndActions(C18155a c18155a, QueueEndActionProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.addSupportedQueueEndActions(value);
        }

        public final /* synthetic */ void addSupportedRate(C18155a c18155a, float f10) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.addSupportedRate(f10);
        }

        public final void clearActive() {
            this._builder.clearActive();
        }

        public final void clearCanScrub() {
            this._builder.clearCanScrub();
        }

        public final void clearCommand() {
            this._builder.clearCommand();
        }

        public final /* synthetic */ void clearCurrentPlaybackSessionTypes(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearCurrentPlaybackSessionTypes();
        }

        public final void clearCurrentQueueEndAction() {
            this._builder.clearCurrentQueueEndAction();
        }

        public final void clearDisabledReason() {
            this._builder.clearDisabledReason();
        }

        public final void clearEnabled() {
            this._builder.clearEnabled();
        }

        public final void clearLocalizedShortTitle() {
            this._builder.clearLocalizedShortTitle();
        }

        public final void clearLocalizedTitle() {
            this._builder.clearLocalizedTitle();
        }

        public final void clearMaximumRating() {
            this._builder.clearMaximumRating();
        }

        public final void clearMinimumRating() {
            this._builder.clearMinimumRating();
        }

        public final void clearNumAvailableSkips() {
            this._builder.clearNumAvailableSkips();
        }

        public final void clearPlaybackSessionIdentifier() {
            this._builder.clearPlaybackSessionIdentifier();
        }

        public final /* synthetic */ void clearPreferredInterval(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearPreferredInterval();
        }

        public final void clearPreferredPlaybackRate() {
            this._builder.clearPreferredPlaybackRate();
        }

        public final void clearPresentationStyle() {
            this._builder.clearPresentationStyle();
        }

        public final void clearProactiveCommandOptions() {
            this._builder.clearProactiveCommandOptions();
        }

        public final void clearRepeatMode() {
            this._builder.clearRepeatMode();
        }

        public final void clearShuffleMode() {
            this._builder.clearShuffleMode();
        }

        public final void clearSkipFrequency() {
            this._builder.clearSkipFrequency();
        }

        public final void clearSkipInterval() {
            this._builder.clearSkipInterval();
        }

        public final void clearSleepTimerFireDate() {
            this._builder.clearSleepTimerFireDate();
        }

        public final void clearSleepTimerStopMode() {
            this._builder.clearSleepTimerStopMode();
        }

        public final void clearSleepTimerTime() {
            this._builder.clearSleepTimerTime();
        }

        public final /* synthetic */ void clearSupportedCustomQueueIdentifier(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSupportedCustomQueueIdentifier();
        }

        public final /* synthetic */ void clearSupportedInsertionPositions(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSupportedInsertionPositions();
        }

        public final /* synthetic */ void clearSupportedPlaybackQueueTypes(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSupportedPlaybackQueueTypes();
        }

        public final /* synthetic */ void clearSupportedPlaybackSessionIdentifiers(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSupportedPlaybackSessionIdentifiers();
        }

        public final /* synthetic */ void clearSupportedPlaybackSessionTypes(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSupportedPlaybackSessionTypes();
        }

        public final /* synthetic */ void clearSupportedQueueEndActions(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSupportedQueueEndActions();
        }

        public final /* synthetic */ void clearSupportedRate(C18155a c18155a) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.clearSupportedRate();
        }

        public final void clearTailInsertionContentItemID() {
            this._builder.clearTailInsertionContentItemID();
        }

        public final void clearUpNextItemCount() {
            this._builder.clearUpNextItemCount();
        }

        public final void clearVocalsControlActive() {
            this._builder.clearVocalsControlActive();
        }

        public final void clearVocalsControlContinuous() {
            this._builder.clearVocalsControlContinuous();
        }

        public final void clearVocalsControlLevel() {
            this._builder.clearVocalsControlLevel();
        }

        public final void clearVocalsControlMaxLevel() {
            this._builder.clearVocalsControlMaxLevel();
        }

        public final void clearVocalsControlMinLevel() {
            this._builder.clearVocalsControlMinLevel();
        }

        public final boolean getActive() {
            return this._builder.getActive();
        }

        public final int getCanScrub() {
            return this._builder.getCanScrub();
        }

        public final CommandProtobuf getCommand() {
            CommandProtobuf command = this._builder.getCommand();
            C19981l.m26524f(command, "getCommand(...)");
            return command;
        }

        public final /* synthetic */ C18155a getCurrentPlaybackSessionTypes() {
            InterfaceC18020w0 currentPlaybackSessionTypesList = this._builder.getCurrentPlaybackSessionTypesList();
            C19981l.m26524f(currentPlaybackSessionTypesList, "getCurrentPlaybackSessionTypesList(...)");
            return new C18155a(currentPlaybackSessionTypesList);
        }

        public final QueueEndActionProtobuf getCurrentQueueEndAction() {
            QueueEndActionProtobuf currentQueueEndAction = this._builder.getCurrentQueueEndAction();
            C19981l.m26524f(currentQueueEndAction, "getCurrentQueueEndAction(...)");
            return currentQueueEndAction;
        }

        public final DisabledReasonProtobuf getDisabledReason() {
            DisabledReasonProtobuf disabledReason = this._builder.getDisabledReason();
            C19981l.m26524f(disabledReason, "getDisabledReason(...)");
            return disabledReason;
        }

        public final boolean getEnabled() {
            return this._builder.getEnabled();
        }

        public final String getLocalizedShortTitle() {
            String localizedShortTitle = this._builder.getLocalizedShortTitle();
            C19981l.m26524f(localizedShortTitle, "getLocalizedShortTitle(...)");
            return localizedShortTitle;
        }

        public final String getLocalizedTitle() {
            String localizedTitle = this._builder.getLocalizedTitle();
            C19981l.m26524f(localizedTitle, "getLocalizedTitle(...)");
            return localizedTitle;
        }

        public final float getMaximumRating() {
            return this._builder.getMaximumRating();
        }

        public final float getMinimumRating() {
            return this._builder.getMinimumRating();
        }

        public final int getNumAvailableSkips() {
            return this._builder.getNumAvailableSkips();
        }

        public final String getPlaybackSessionIdentifier() {
            String playbackSessionIdentifier = this._builder.getPlaybackSessionIdentifier();
            C19981l.m26524f(playbackSessionIdentifier, "getPlaybackSessionIdentifier(...)");
            return playbackSessionIdentifier;
        }

        public final /* synthetic */ C18155a getPreferredInterval() {
            List<Double> preferredIntervalList = this._builder.getPreferredIntervalList();
            C19981l.m26524f(preferredIntervalList, "getPreferredIntervalList(...)");
            return new C18155a(preferredIntervalList);
        }

        public final float getPreferredPlaybackRate() {
            return this._builder.getPreferredPlaybackRate();
        }

        public final int getPresentationStyle() {
            return this._builder.getPresentationStyle();
        }

        public final CommandOptionsProtobuf getProactiveCommandOptions() {
            CommandOptionsProtobuf proactiveCommandOptions = this._builder.getProactiveCommandOptions();
            C19981l.m26524f(proactiveCommandOptions, "getProactiveCommandOptions(...)");
            return proactiveCommandOptions;
        }

        public final CommandOptionsProtobuf getProactiveCommandOptionsOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return CommandInfoProtobufKtKt.getProactiveCommandOptionsOrNull(dsl._builder);
        }

        public final RepeatModeProtobuf getRepeatMode() {
            RepeatModeProtobuf repeatMode = this._builder.getRepeatMode();
            C19981l.m26524f(repeatMode, "getRepeatMode(...)");
            return repeatMode;
        }

        public final ShuffleModeProtobuf getShuffleMode() {
            ShuffleModeProtobuf shuffleMode = this._builder.getShuffleMode();
            C19981l.m26524f(shuffleMode, "getShuffleMode(...)");
            return shuffleMode;
        }

        public final int getSkipFrequency() {
            return this._builder.getSkipFrequency();
        }

        public final int getSkipInterval() {
            return this._builder.getSkipInterval();
        }

        public final double getSleepTimerFireDate() {
            return this._builder.getSleepTimerFireDate();
        }

        public final SleepTimerStopModeProtobuf getSleepTimerStopMode() {
            SleepTimerStopModeProtobuf sleepTimerStopMode = this._builder.getSleepTimerStopMode();
            C19981l.m26524f(sleepTimerStopMode, "getSleepTimerStopMode(...)");
            return sleepTimerStopMode;
        }

        public final double getSleepTimerTime() {
            return this._builder.getSleepTimerTime();
        }

        public final /* synthetic */ C18155a getSupportedCustomQueueIdentifier() {
            InterfaceC18020w0 supportedCustomQueueIdentifierList = this._builder.getSupportedCustomQueueIdentifierList();
            C19981l.m26524f(supportedCustomQueueIdentifierList, "getSupportedCustomQueueIdentifierList(...)");
            return new C18155a(supportedCustomQueueIdentifierList);
        }

        public final /* synthetic */ C18155a getSupportedInsertionPositions() {
            List<Integer> supportedInsertionPositionsList = this._builder.getSupportedInsertionPositionsList();
            C19981l.m26524f(supportedInsertionPositionsList, "getSupportedInsertionPositionsList(...)");
            return new C18155a(supportedInsertionPositionsList);
        }

        public final /* synthetic */ C18155a getSupportedPlaybackQueueTypes() {
            List<Integer> supportedPlaybackQueueTypesList = this._builder.getSupportedPlaybackQueueTypesList();
            C19981l.m26524f(supportedPlaybackQueueTypesList, "getSupportedPlaybackQueueTypesList(...)");
            return new C18155a(supportedPlaybackQueueTypesList);
        }

        public final /* synthetic */ C18155a getSupportedPlaybackSessionIdentifiers() {
            List<PreloadedPlaybackSessionInfo> supportedPlaybackSessionIdentifiersList = this._builder.getSupportedPlaybackSessionIdentifiersList();
            C19981l.m26524f(supportedPlaybackSessionIdentifiersList, "getSupportedPlaybackSessionIdentifiersList(...)");
            return new C18155a(supportedPlaybackSessionIdentifiersList);
        }

        public final /* synthetic */ C18155a getSupportedPlaybackSessionTypes() {
            InterfaceC18020w0 supportedPlaybackSessionTypesList = this._builder.getSupportedPlaybackSessionTypesList();
            C19981l.m26524f(supportedPlaybackSessionTypesList, "getSupportedPlaybackSessionTypesList(...)");
            return new C18155a(supportedPlaybackSessionTypesList);
        }

        public final /* synthetic */ C18155a getSupportedQueueEndActions() {
            List<QueueEndActionProtobuf> supportedQueueEndActionsList = this._builder.getSupportedQueueEndActionsList();
            C19981l.m26524f(supportedQueueEndActionsList, "getSupportedQueueEndActionsList(...)");
            return new C18155a(supportedQueueEndActionsList);
        }

        public final /* synthetic */ C18155a getSupportedRate() {
            List<Float> supportedRateList = this._builder.getSupportedRateList();
            C19981l.m26524f(supportedRateList, "getSupportedRateList(...)");
            return new C18155a(supportedRateList);
        }

        public final String getTailInsertionContentItemID() {
            String tailInsertionContentItemID = this._builder.getTailInsertionContentItemID();
            C19981l.m26524f(tailInsertionContentItemID, "getTailInsertionContentItemID(...)");
            return tailInsertionContentItemID;
        }

        public final int getUpNextItemCount() {
            return this._builder.getUpNextItemCount();
        }

        public final boolean getVocalsControlActive() {
            return this._builder.getVocalsControlActive();
        }

        public final boolean getVocalsControlContinuous() {
            return this._builder.getVocalsControlContinuous();
        }

        public final float getVocalsControlLevel() {
            return this._builder.getVocalsControlLevel();
        }

        public final float getVocalsControlMaxLevel() {
            return this._builder.getVocalsControlMaxLevel();
        }

        public final float getVocalsControlMinLevel() {
            return this._builder.getVocalsControlMinLevel();
        }

        public final boolean hasActive() {
            return this._builder.hasActive();
        }

        public final boolean hasCanScrub() {
            return this._builder.hasCanScrub();
        }

        public final boolean hasCommand() {
            return this._builder.hasCommand();
        }

        public final boolean hasCurrentQueueEndAction() {
            return this._builder.hasCurrentQueueEndAction();
        }

        public final boolean hasDisabledReason() {
            return this._builder.hasDisabledReason();
        }

        public final boolean hasEnabled() {
            return this._builder.hasEnabled();
        }

        public final boolean hasLocalizedShortTitle() {
            return this._builder.hasLocalizedShortTitle();
        }

        public final boolean hasLocalizedTitle() {
            return this._builder.hasLocalizedTitle();
        }

        public final boolean hasMaximumRating() {
            return this._builder.hasMaximumRating();
        }

        public final boolean hasMinimumRating() {
            return this._builder.hasMinimumRating();
        }

        public final boolean hasNumAvailableSkips() {
            return this._builder.hasNumAvailableSkips();
        }

        public final boolean hasPlaybackSessionIdentifier() {
            return this._builder.hasPlaybackSessionIdentifier();
        }

        public final boolean hasPreferredPlaybackRate() {
            return this._builder.hasPreferredPlaybackRate();
        }

        public final boolean hasPresentationStyle() {
            return this._builder.hasPresentationStyle();
        }

        public final boolean hasProactiveCommandOptions() {
            return this._builder.hasProactiveCommandOptions();
        }

        public final boolean hasRepeatMode() {
            return this._builder.hasRepeatMode();
        }

        public final boolean hasShuffleMode() {
            return this._builder.hasShuffleMode();
        }

        public final boolean hasSkipFrequency() {
            return this._builder.hasSkipFrequency();
        }

        public final boolean hasSkipInterval() {
            return this._builder.hasSkipInterval();
        }

        public final boolean hasSleepTimerFireDate() {
            return this._builder.hasSleepTimerFireDate();
        }

        public final boolean hasSleepTimerStopMode() {
            return this._builder.hasSleepTimerStopMode();
        }

        public final boolean hasSleepTimerTime() {
            return this._builder.hasSleepTimerTime();
        }

        public final boolean hasTailInsertionContentItemID() {
            return this._builder.hasTailInsertionContentItemID();
        }

        public final boolean hasUpNextItemCount() {
            return this._builder.hasUpNextItemCount();
        }

        public final boolean hasVocalsControlActive() {
            return this._builder.hasVocalsControlActive();
        }

        public final boolean hasVocalsControlContinuous() {
            return this._builder.hasVocalsControlContinuous();
        }

        public final boolean hasVocalsControlLevel() {
            return this._builder.hasVocalsControlLevel();
        }

        public final boolean hasVocalsControlMaxLevel() {
            return this._builder.hasVocalsControlMaxLevel();
        }

        public final boolean hasVocalsControlMinLevel() {
            return this._builder.hasVocalsControlMinLevel();
        }

        public final /* synthetic */ void plusAssignAllCurrentPlaybackSessionTypes(C18155a<String, CurrentPlaybackSessionTypesProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllCurrentPlaybackSessionTypes(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllPreferredInterval(C18155a<Double, PreferredIntervalProxy> c18155a, Iterable<Double> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllPreferredInterval(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSupportedCustomQueueIdentifier(C18155a<String, SupportedCustomQueueIdentifierProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSupportedCustomQueueIdentifier(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSupportedInsertionPositions(C18155a<Integer, SupportedInsertionPositionsProxy> c18155a, Iterable<Integer> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSupportedInsertionPositions(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSupportedPlaybackQueueTypes(C18155a<Integer, SupportedPlaybackQueueTypesProxy> c18155a, Iterable<Integer> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSupportedPlaybackQueueTypes(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSupportedPlaybackSessionIdentifiers(C18155a<PreloadedPlaybackSessionInfo, SupportedPlaybackSessionIdentifiersProxy> c18155a, Iterable<PreloadedPlaybackSessionInfo> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSupportedPlaybackSessionIdentifiers(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSupportedPlaybackSessionTypes(C18155a<String, SupportedPlaybackSessionTypesProxy> c18155a, Iterable<String> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSupportedPlaybackSessionTypes(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSupportedQueueEndActions(C18155a<QueueEndActionProtobuf, SupportedQueueEndActionsProxy> c18155a, Iterable<? extends QueueEndActionProtobuf> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSupportedQueueEndActions(c18155a, values);
        }

        public final /* synthetic */ void plusAssignAllSupportedRate(C18155a<Float, SupportedRateProxy> c18155a, Iterable<Float> values) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(values, "values");
            addAllSupportedRate(c18155a, values);
        }

        public final /* synthetic */ void plusAssignCurrentPlaybackSessionTypes(C18155a<String, CurrentPlaybackSessionTypesProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addCurrentPlaybackSessionTypes(c18155a, value);
        }

        public final /* synthetic */ void plusAssignPreferredInterval(C18155a<Double, PreferredIntervalProxy> c18155a, double d10) {
            C19981l.m26525g(c18155a, "<this>");
            addPreferredInterval(c18155a, d10);
        }

        public final /* synthetic */ void plusAssignSupportedCustomQueueIdentifier(C18155a<String, SupportedCustomQueueIdentifierProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addSupportedCustomQueueIdentifier(c18155a, value);
        }

        public final /* synthetic */ void plusAssignSupportedInsertionPositions(C18155a<Integer, SupportedInsertionPositionsProxy> c18155a, int i10) {
            C19981l.m26525g(c18155a, "<this>");
            addSupportedInsertionPositions(c18155a, i10);
        }

        public final /* synthetic */ void plusAssignSupportedPlaybackQueueTypes(C18155a<Integer, SupportedPlaybackQueueTypesProxy> c18155a, int i10) {
            C19981l.m26525g(c18155a, "<this>");
            addSupportedPlaybackQueueTypes(c18155a, i10);
        }

        public final /* synthetic */ void plusAssignSupportedPlaybackSessionIdentifiers(C18155a<PreloadedPlaybackSessionInfo, SupportedPlaybackSessionIdentifiersProxy> c18155a, PreloadedPlaybackSessionInfo value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addSupportedPlaybackSessionIdentifiers(c18155a, value);
        }

        public final /* synthetic */ void plusAssignSupportedPlaybackSessionTypes(C18155a<String, SupportedPlaybackSessionTypesProxy> c18155a, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addSupportedPlaybackSessionTypes(c18155a, value);
        }

        public final /* synthetic */ void plusAssignSupportedQueueEndActions(C18155a<QueueEndActionProtobuf, SupportedQueueEndActionsProxy> c18155a, QueueEndActionProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            addSupportedQueueEndActions(c18155a, value);
        }

        public final /* synthetic */ void plusAssignSupportedRate(C18155a<Float, SupportedRateProxy> c18155a, float f10) {
            C19981l.m26525g(c18155a, "<this>");
            addSupportedRate(c18155a, f10);
        }

        public final void setActive(boolean z10) {
            this._builder.setActive(z10);
        }

        public final void setCanScrub(int i10) {
            this._builder.setCanScrub(i10);
        }

        public final void setCommand(CommandProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setCommand(value);
        }

        public final /* synthetic */ void setCurrentPlaybackSessionTypes(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setCurrentPlaybackSessionTypes(i10, value);
        }

        public final void setCurrentQueueEndAction(QueueEndActionProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setCurrentQueueEndAction(value);
        }

        public final void setDisabledReason(DisabledReasonProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setDisabledReason(value);
        }

        public final void setEnabled(boolean z10) {
            this._builder.setEnabled(z10);
        }

        public final void setLocalizedShortTitle(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLocalizedShortTitle(value);
        }

        public final void setLocalizedTitle(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setLocalizedTitle(value);
        }

        public final void setMaximumRating(float f10) {
            this._builder.setMaximumRating(f10);
        }

        public final void setMinimumRating(float f10) {
            this._builder.setMinimumRating(f10);
        }

        public final void setNumAvailableSkips(int i10) {
            this._builder.setNumAvailableSkips(i10);
        }

        public final void setPlaybackSessionIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setPlaybackSessionIdentifier(value);
        }

        public final /* synthetic */ void setPreferredInterval(C18155a c18155a, int i10, double d10) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.setPreferredInterval(i10, d10);
        }

        public final void setPreferredPlaybackRate(float f10) {
            this._builder.setPreferredPlaybackRate(f10);
        }

        public final void setPresentationStyle(int i10) {
            this._builder.setPresentationStyle(i10);
        }

        public final void setProactiveCommandOptions(CommandOptionsProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setProactiveCommandOptions(value);
        }

        public final void setRepeatMode(RepeatModeProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setRepeatMode(value);
        }

        public final void setShuffleMode(ShuffleModeProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setShuffleMode(value);
        }

        public final void setSkipFrequency(int i10) {
            this._builder.setSkipFrequency(i10);
        }

        public final void setSkipInterval(int i10) {
            this._builder.setSkipInterval(i10);
        }

        public final void setSleepTimerFireDate(double d10) {
            this._builder.setSleepTimerFireDate(d10);
        }

        public final void setSleepTimerStopMode(SleepTimerStopModeProtobuf value) {
            C19981l.m26525g(value, "value");
            this._builder.setSleepTimerStopMode(value);
        }

        public final void setSleepTimerTime(double d10) {
            this._builder.setSleepTimerTime(d10);
        }

        public final /* synthetic */ void setSupportedCustomQueueIdentifier(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setSupportedCustomQueueIdentifier(i10, value);
        }

        public final /* synthetic */ void setSupportedInsertionPositions(C18155a c18155a, int i10, int i11) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.setSupportedInsertionPositions(i10, i11);
        }

        public final /* synthetic */ void setSupportedPlaybackQueueTypes(C18155a c18155a, int i10, int i11) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.setSupportedPlaybackQueueTypes(i10, i11);
        }

        public final /* synthetic */ void setSupportedPlaybackSessionIdentifiers(C18155a c18155a, int i10, PreloadedPlaybackSessionInfo value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setSupportedPlaybackSessionIdentifiers(i10, value);
        }

        public final /* synthetic */ void setSupportedPlaybackSessionTypes(C18155a c18155a, int i10, String value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setSupportedPlaybackSessionTypes(i10, value);
        }

        public final /* synthetic */ void setSupportedQueueEndActions(C18155a c18155a, int i10, QueueEndActionProtobuf value) {
            C19981l.m26525g(c18155a, "<this>");
            C19981l.m26525g(value, "value");
            this._builder.setSupportedQueueEndActions(i10, value);
        }

        public final /* synthetic */ void setSupportedRate(C18155a c18155a, int i10, float f10) {
            C19981l.m26525g(c18155a, "<this>");
            this._builder.setSupportedRate(i10, f10);
        }

        public final void setTailInsertionContentItemID(String value) {
            C19981l.m26525g(value, "value");
            this._builder.setTailInsertionContentItemID(value);
        }

        public final void setUpNextItemCount(int i10) {
            this._builder.setUpNextItemCount(i10);
        }

        public final void setVocalsControlActive(boolean z10) {
            this._builder.setVocalsControlActive(z10);
        }

        public final void setVocalsControlContinuous(boolean z10) {
            this._builder.setVocalsControlContinuous(z10);
        }

        public final void setVocalsControlLevel(float f10) {
            this._builder.setVocalsControlLevel(f10);
        }

        public final void setVocalsControlMaxLevel(float f10) {
            this._builder.setVocalsControlMaxLevel(f10);
        }

        public final void setVocalsControlMinLevel(float f10) {
            this._builder.setVocalsControlMinLevel(f10);
        }

        private Dsl(CommandInfoProtobuf.Builder builder) {
            this._builder = builder;
        }
    }

    private CommandInfoProtobufKt() {
    }
}
